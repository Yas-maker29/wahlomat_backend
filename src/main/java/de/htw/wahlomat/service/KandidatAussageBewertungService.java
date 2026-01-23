package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.KandidatAussageBewertungRequest;
import de.htw.wahlomat.model.Aussage;
import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.model.KandidatAussageBewertung;
import de.htw.wahlomat.repository.AussageRepository;
import de.htw.wahlomat.repository.KandidatenRepository;
import de.htw.wahlomat.repository.KandidatAussageBewertungRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import de.htw.wahlomat.dto.KandidatBewertungDto;
import java.util.List;
import java.util.stream.Collectors;

import java.util.UUID;

@Service
public class KandidatAussageBewertungService {

    private final KandidatAussageBewertungRepository bewertungRepository;
    private final KandidatenRepository kandidatenRepository;
    private final AussageRepository aussageRepository;

    @Autowired
    public KandidatAussageBewertungService(
            KandidatAussageBewertungRepository bewertungRepository,
            KandidatenRepository kandidatenRepository,
            AussageRepository aussageRepository ) {
        this.bewertungRepository = bewertungRepository;
        this.kandidatenRepository = kandidatenRepository;
        this.aussageRepository = aussageRepository;
    }

    /**
     * Speichert die Bewertung eines Kandidaten für eine Aussage.
     * Stellt sicher, dass die Bewertung nur einmal pro Kandidat/Aussage-Paar erfolgt.
     *
     * @param request Das DTO mit den Bewertungsdaten.
     * @return Die gespeicherte KandidatAussageBewertung-Entity.
     */
    public KandidatAussageBewertung speichereBewertung(KandidatAussageBewertungRequest request) {
        UUID kandidatId = request.getKandidatId();
        UUID aussageId = request.getAussageId();
        int punkte = request.getPunkte();

        // 1. Validierung der Punkte (entspricht der CHECK-Constraint in SQL)
        if (punkte < 0 || punkte > 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Punkte müssen zwischen 0 und 10 liegen.");
        }

        // 2. Prüfen, ob Kandidat und Aussage existieren (entspricht den FOREIGN KEY Constraints)
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kandidat nicht gefunden."));

        Aussage aussage = aussageRepository.findById(aussageId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aussage nicht gefunden."));

        // 3. Eindeutigkeitsprüfung: Hat der Kandidat diese Aussage bereits bewertet?
        // (Entspricht dem PRIMARY KEY Constraint, wird hier aber explizit für eine bessere Fehlermeldung geprüft)
        if (bewertungRepository.findByKandidatIdAndAussageId(kandidatId, aussageId).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Dieser Kandidat hat diese Aussage bereits bewertet.");
        }

        // 4. Neue Bewertung erstellen und speichern
        KandidatAussageBewertung neueBewertung = new KandidatAussageBewertung(kandidat, aussage, punkte);

        return bewertungRepository.save(neueBewertung);
    }


    public List<KandidatBewertungDto> holeBewertungenVonKandidat(UUID kandidatId) {
        return bewertungRepository.findAllByKandidat_Id(kandidatId)
                .stream()
                .map(b -> new KandidatBewertungDto(b.getAussage().getId(), b.getPunkte()))
                .collect(Collectors.toList());
    }
}
