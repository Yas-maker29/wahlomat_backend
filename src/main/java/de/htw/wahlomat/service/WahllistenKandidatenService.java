package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.KandidatListenDto;
import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.model.WahllisteKandidat;
import de.htw.wahlomat.repository.KandidatenRepository;
import de.htw.wahlomat.repository.WahllisteKandidatRepository;
import de.htw.wahlomat.repository.WahllisteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class WahllistenKandidatenService {

    private final WahllisteRepository wahllisteRepository;
    private final WahllisteKandidatRepository wahllisteKandidatRepository;
    private final KandidatenRepository kandidatenRepository;

    public WahllistenKandidatenService(
            WahllisteRepository wahllisteRepository,
            WahllisteKandidatRepository wahllisteKandidatRepository,
            KandidatenRepository kandidatenRepository
    ) {
        this.wahllisteRepository = wahllisteRepository;
        this.wahllisteKandidatRepository = wahllisteKandidatRepository;
        this.kandidatenRepository = kandidatenRepository;
    }
    /*service braucht diese repositories um:
    wahlliste zu pruefen,zuordnung holen, kandidaten laden*/

    public List<KandidatListenDto> getKandidatenVonWahlliste(UUID wahllisteId) {

        // Status 404, wenn Wahlliste nicht in DB gefunden wird
        if (!wahllisteRepository.existsById(wahllisteId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Wahlliste nicht gefunden: " + wahllisteId
            );
        }

        // Kandidaten-IDs aus der Join-Tabelle holen
        List<UUID> kandidatIds = wahllisteKandidatRepository.findByWahllisteId(wahllisteId)
                .stream()
                .map(wk -> wk.getKandidatId())
                .distinct()
                .toList();//liste aller kandidaten, die auf liste stehen

        if (kandidatIds.isEmpty()) {
            return List.of(); // falls liste wahlliste lehr ist, lehre kandidaten liste zurueckgeben
        }

        // Kandidaten laden durch liste von kandidatenids
        List<Kandidat> kandidaten = kandidatenRepository.findAllById(kandidatIds);

        // fuer jeden kandidaten wird ein KandidatenListenDto erstellt und als Liste ans FE gesendet
        return kandidaten.stream()
                .map(k -> new KandidatListenDto(
                        k.getId(),
                        k.getVorname(),
                        k.getNachname(),
                        k.getMatrikelnummer()
                ))
                .toList();

    }

    public void entferneKandidatVonWahlliste(UUID wahllisteId, UUID kandidatId) {

        // 404, wenn Wahlliste nicht existiert
        if (!wahllisteRepository.existsById(wahllisteId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Wahlliste nicht gefunden: " + wahllisteId
            );
        }
        //wenn kandidat nicht existiert
        if (!kandidatenRepository.existsById(kandidatId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Kandidat nicht gefunden: " + kandidatId);
        }
        // falls kandidat nicht auf liste steht
        WahllisteKandidat zuordnung = wahllisteKandidatRepository
                .findByWahllisteIdAndKandidatId(wahllisteId, kandidatId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Kandidat ist nicht auf dieser Wahlliste eingetragen."
                ));

        // Nur die Zuordnung loeschen , kandidat wird nicht geloescht
        wahllisteKandidatRepository.delete(zuordnung);
    }
}
