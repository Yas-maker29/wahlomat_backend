package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.*;
import de.htw.wahlomat.model.*;
import de.htw.wahlomat.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MatchingService {

    private static final int MAX_PUNKTE_PRO_AUSSAGE = 10;
    private static final int TOP_N = 3;

    private final WaehlerRepository waehlerRepository;
    private final WaehlerAussageBewertungRepository waehlerAussageBewertungRepository;
    private final GremiumRepository gremiumRepository;
    private final WahllisteRepository wahllisteRepository;
    private final WahllisteKandidatRepository wahllisteKandidatRepository;
    private final KandidatenRepository kandidatenRepository;
    private final KandidatAussageBewertungRepository kandidatAussageBewertungRepository;

    public MatchingService(
            WaehlerRepository waehlerRepository,
            WaehlerAussageBewertungRepository waehlerAussageBewertungRepository,
            GremiumRepository gremiumRepository,
            WahllisteRepository wahllisteRepository,
            WahllisteKandidatRepository wahllisteKandidatRepository,
            KandidatenRepository kandidatenRepository,
            KandidatAussageBewertungRepository kandidatAussageBewertungRepository
    ) {
        this.waehlerRepository = waehlerRepository;
        this.waehlerAussageBewertungRepository = waehlerAussageBewertungRepository;
        this.gremiumRepository = gremiumRepository;
        this.wahllisteRepository = wahllisteRepository;
        this.wahllisteKandidatRepository = wahllisteKandidatRepository;
        this.kandidatenRepository = kandidatenRepository;
        this.kandidatAussageBewertungRepository = kandidatAussageBewertungRepository;
    }

    @Transactional(readOnly = true)
    public MatchingAntwort berechneMatching(UUID waehlerId) {

        Waehler waehler = waehlerRepository.findById(waehlerId)
                .orElseThrow(() -> new IllegalArgumentException("Wähler nicht gefunden: " + waehlerId));

        UUID fbId = (waehler.getFachbereich() != null) ? waehler.getFachbereich().getId() : null;
        String fbName = (waehler.getFachbereich() != null) ? waehler.getFachbereich().getName() : null;

        Map<UUID, Integer> waehlerPunkte = ladeWaehlerPunkte(waehlerId);
        int anzahlAussagen = waehlerPunkte.size();

        if (anzahlAussagen == 0) {
            return new MatchingAntwort(waehlerId, fbId, fbName, List.of());
        }

        List<Gremium> gremien = gremiumRepository.findAll();
        List<MatchingGremiumAntwort> ergebnisse = new ArrayList<>();

        for (Gremium gremium : gremien) {

            // 1) Wahllisten pro Gremium
            List<Wahlliste> listen = wahllistenFuerGremium(gremium);

            // 2) fb-gebunden, wenn mind. eine Wahlliste fachbereich != null hat
            boolean fbGebunden = listen.stream().anyMatch(l -> l.getFachbereich() != null);
            UUID gremiumFbId = fbGebunden ? fbId : null;
            String gremiumFbName = fbGebunden ? fbName : null;


            // 3) Filtern nur wenn fb-gebunden
            if (fbGebunden) {
                if (fbId == null) {
                    ergebnisse.add(new MatchingGremiumAntwort(getGremiumId(gremium), getGremiumName(gremium),null, null,   List.of()));
                    continue;
                }
                listen = listen.stream()
                        .filter(l -> l.getFachbereich() != null && fbId.equals(l.getFachbereich().getId()))
                        .toList();
            }

            if (listen.isEmpty()) {
                continue;
            }

            // 4) Kandidaten-Pool + Mapping Kandidat -> (Listen in diesem Gremium)
            Map<UUID, Set<Wahlliste>> kandidatZuListen = new HashMap<>();
            Set<UUID> kandidatIds = new HashSet<>();

            for (Wahlliste liste : listen) {
                List<WahllisteKandidat> joins = joinsFuerWahlliste(liste);

                for (WahllisteKandidat join : joins) {
                    UUID kandidatId = kandidatIdAusJoin(join);
                    if (kandidatId == null) continue;

                    kandidatIds.add(kandidatId);
                    kandidatZuListen.computeIfAbsent(kandidatId, k -> new HashSet<>()).add(liste);
                }
            }

            if (kandidatIds.isEmpty()) {

                continue;
            }

            List<Kandidat> kandidaten = kandidatenRepository.findAllById(kandidatIds);

            // 5) Scores + Top-3 + Wahllisten im Response
            List<MatchingKandidatAntwort> top = kandidaten.stream()
                    .map(k -> {
                        double prozent = berechneKandidatProzent(k, waehlerPunkte, anzahlAussagen);
                        String name = (k.getVorname() + " " + k.getNachname()).trim();

                        List<WahllisteKurzAntwort> wlisten = kandidatZuListen
                                .getOrDefault(k.getId(), Set.of())
                                .stream()
                                .map(w -> new WahllisteKurzAntwort(w.getId(), w.getListenname()))
                                .sorted(Comparator.comparing(WahllisteKurzAntwort::getListenname, String.CASE_INSENSITIVE_ORDER))
                                .toList();

                        return new MatchingKandidatAntwort(k.getId(), name, round1(prozent), wlisten);
                    })
                    .filter(x -> x.getProzent() > 0)        // <--  0% raus
                    .sorted(Comparator.comparingDouble(MatchingKandidatAntwort::getProzent).reversed())
                    .limit(TOP_N)
                    .toList();
            if (top.isEmpty()) {
                continue; // Gremium nicht anzeigen, wenn keine Kandidaten übrig sind
            }
            ergebnisse.add(new MatchingGremiumAntwort(getGremiumId(gremium), getGremiumName(gremium),gremiumFbId,
                    gremiumFbName, top));
        }

        return new MatchingAntwort(waehlerId, fbId, fbName, ergebnisse);
    }

    private Map<UUID, Integer> ladeWaehlerPunkte(UUID waehlerId) {
        List<WaehlerAussageBewertung> rows = waehlerAussageBewertungRepository.findAllByWaehler_Id(waehlerId);

        Map<UUID, Integer> map = new HashMap<>();
        for (WaehlerAussageBewertung r : rows) {
            if (r.getAussage() == null || r.getAussage().getId() == null) continue;
            map.put(r.getAussage().getId(), clamp(r.getPunkte(), 0, MAX_PUNKTE_PRO_AUSSAGE));
        }
        return map;
    }

    private double berechneKandidatProzent(Kandidat kandidat, Map<UUID, Integer> waehlerPunkte, int anzahlAussagen) {

        // 1) Kandidat-Punkte laden (WICHTIG: das fehlt bei dir!)
        Map<UUID, Integer> kandidatPunkte = kandidatAussageBewertungRepository
                .findAllByKandidat_Id(kandidat.getId())
                .stream()
                .filter(x -> x.getAussage() != null && x.getAussage().getId() != null)
                .collect(Collectors.toMap(
                        x -> x.getAussage().getId(),
                        x -> clamp(x.getPunkte(), 0, MAX_PUNKTE_PRO_AUSSAGE),
                        (a, b) -> b
                ));

        int scoreSum = 0;
        int counted = 0;

        // 2) Vergleich
        for (Map.Entry<UUID, Integer> e : waehlerPunkte.entrySet()) {
            UUID aussageId = e.getKey();
            int w = e.getValue();

            Integer kObj = kandidatPunkte.get(aussageId); // null = Kandidat hat nicht bewertet
            if (kObj == null) {
                continue; // nicht zählen
            }

            int k = kObj;

            // beide 0 => ignorieren (damit 0/0 nicht 100% ergibt)
           /* if (w == 0 && k == 0) {
                continue;
            }*/

            scoreSum += (MAX_PUNKTE_PRO_AUSSAGE - Math.abs(w - k));
            counted++;
        }

        int maxScore = counted * MAX_PUNKTE_PRO_AUSSAGE;
        return (maxScore == 0) ? 0.0 : (scoreSum * 100.0) / maxScore;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
    private static double round1(double v) {
        return Math.round(v * 10.0) / 10.0;
    }

    // --- Repo-Helfer: hier nur 1 Stelle anpassen, falls eure Feldnamen anders sind ---

    private List<Wahlliste> wahllistenFuerGremium(Gremium gremium) {
        // Variante 1 (wenn Gremium-ID Feld = gremiumId und Getter = getGremiumId):
        return wahllisteRepository.findAllByGremium_GremiumId(getGremiumId(gremium));

        // Variante 2 (falls Gremium standard getId()):
        // return wahllisteRepository.findAllByGremium_Id(gremium.getId());
    }

    private List<WahllisteKandidat> joinsFuerWahlliste(Wahlliste liste) {
        // Variante A: Join-Entity hat UUID-Feld "wahllisteId"
        return wahllisteKandidatRepository.findAllByWahllisteId(liste.getId());

        // Variante B: Join-Entity hat Relation "wahlliste"
        // return wahllisteKandidatRepository.findAllByWahlliste_Id(liste.getId());
    }

    private UUID kandidatIdAusJoin(WahllisteKandidat join) {
        // Variante A: Join-Entity hat UUID-Feld "kandidatId"
        return join.getKandidatId();

        // Variante B: Join-Entity hat Relation "kandidat"
        // return join.getKandidat().getId();
    }

    private UUID getGremiumId(Gremium g) {
        // wenn euer Feld wirklich gremiumId heißt:
        return g.getGremiumId();

        // falls es getId() ist:
        // return g.getId();
    }

    private String getGremiumName(Gremium g) {
        return g.getName();
    }
}

