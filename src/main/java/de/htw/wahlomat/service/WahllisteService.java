package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.WahllisteAntwort;
import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.model.Wahlliste;
import de.htw.wahlomat.model.WahllisteKandidat;
import de.htw.wahlomat.repository.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class WahllisteService {
    private final WahllisteRepository wahllisteRepository;
    private final WahllisteKandidatRepository wahllisteKandidatRepository;
    private final KandidatenRepository kandidatenRepository;

    public WahllisteService(WahllisteRepository wahllisteRepository, 
                            WahllisteKandidatRepository wahllisteKandidatRepository,
                            KandidatenRepository kandidatenRepository) {
        this.wahllisteRepository = wahllisteRepository;
        this.wahllisteKandidatRepository = wahllisteKandidatRepository;
        this.kandidatenRepository = kandidatenRepository;
    }

    public void fuegeKandidatZuListeHinzu(UUID wahllisteId, UUID kandidatId) {
        if (!wahllisteRepository.existsById(wahllisteId)) 
            throw new IllegalArgumentException("Wahlliste existiert nicht.");
        
        if (!kandidatenRepository.existsById(kandidatId)) 
            throw new IllegalArgumentException("Kandidat existiert nicht.");
        
        if (wahllisteKandidatRepository.findByWahllisteIdAndKandidatId(wahllisteId, kandidatId).isPresent())
            throw new IllegalArgumentException("Kandidat ist bereits auf dieser Liste.");

        wahllisteKandidatRepository.save(new WahllisteKandidat(wahllisteId, kandidatId));
    }

    public List<Kandidat> holeKandidatenVonListe(UUID wahllisteId) {
        List<WahllisteKandidat> verknuepfungen = wahllisteKandidatRepository.findByWahllisteId(wahllisteId);
        return verknuepfungen.stream()
                .map(v -> kandidatenRepository.findById(v.getKandidatId()).orElse(null))
                .filter(k -> k != null)
                .collect(Collectors.toList());
    }

    public WahllisteAntwort holeWahllisteDetails(UUID wahllisteId) {
        Wahlliste w = wahllisteRepository.findById(wahllisteId)
                .orElseThrow(() -> new IllegalArgumentException("Wahlliste nicht gefunden"));

        return new WahllisteAntwort(
                w.getId(),
                w.getListenname(),
                w.getGremium().getGremiumId(),
                w.getGremium().getName()
        );
    }


    public void entferneKandidatVonListe(UUID wahllisteId, UUID kandidatId) {
        WahllisteKandidat verknuepfung = wahllisteKandidatRepository.findByWahllisteIdAndKandidatId(wahllisteId, kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat ist nicht auf dieser Liste."));
        wahllisteKandidatRepository.delete(verknuepfung);
    }

    public List<WahllisteAntwort> getVerfuegbareWahllisten(UUID kandidatId) {
        // 1. Kandidat aus der Datenbank laden
        // Falls nicht vorhanden, wird ein Fehler geworfen
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new RuntimeException("Kandidat nicht gefunden"));

        UUID fachbereichId = kandidat.getFachbereichId();

        // 2. Alle relevanten Wahllisten sammeln:
        //    - Listen, die zum Fachbereich des Kandidaten gehoeren
        //    - Globale Listen, die keinem Fachbereich zugeordnet sind (z. B. Kuratorium)
        List<Wahlliste> fachbereichsWahllisten = wahllisteRepository.findByFachbereich_Id(fachbereichId);
        List<Wahlliste> globaleWahllisten = wahllisteRepository.findByFachbereichIsNull();

        List<Wahlliste> alleWahllisten = new ArrayList<>();
        alleWahllisten.addAll(fachbereichsWahllisten);
        alleWahllisten.addAll(globaleWahllisten);

        // 3. Bereits vom Kandidaten gewaehlte Wahllisten abrufen
        List<WahllisteKandidat> gewaehlt = wahllisteKandidatRepository.findByKandidatId(kandidatId);

        // 4. Gremium-IDs der bereits gewaehlten Listen ermitteln
        //    Diese Gremien duerfen nicht mehrfach gewaehlt werden
        Set<UUID> gesperrteGremiumIds = gewaehlt.stream()
                .map(wk -> wahllisteRepository.findById(wk.getWahllisteId())
                        .orElseThrow(() -> new RuntimeException("Wahlliste nicht gefunden"))
                        .getGremium()
                        .getGremiumId())
                .collect(Collectors.toSet());

        // 5. Verfuegbare Wahllisten filtern und in DTOs umwandeln
        //    - Nur Listen, deren Gremium noch nicht gewaehlt wurde
        //    - Nur notwendige Felder fuer die API werden uebertragen
        return alleWahllisten.stream()
                .filter(wl -> !gesperrteGremiumIds.contains(wl.getGremium().getGremiumId()))
                .map(wl -> new WahllisteAntwort(
                        wl.getId(),
                        wl.getListenname(),
                        wl.getGremium().getGremiumId(),
                        wl.getGremium().getName()
                ))
                .toList();
    }

    public boolean kandidatHatMindestensEineWahlliste(UUID kandidatId) {
        if (!kandidatenRepository.existsById(kandidatId)) {
            throw new RuntimeException("Kandidat nicht gefunden");
            // wenn du es sauberer willst: ResponseStatusException(404). Aber du nutzt hier aktuell RuntimeException.
        }

        return wahllisteKandidatRepository.existsByKandidatId(kandidatId);
    }

}
