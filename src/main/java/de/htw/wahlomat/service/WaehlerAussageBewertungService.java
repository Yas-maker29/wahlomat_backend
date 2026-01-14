package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.WaehlerAussageBewertungRequest;
import de.htw.wahlomat.model.Aussage;
import de.htw.wahlomat.model.Waehler;
import de.htw.wahlomat.model.WaehlerAussageBewertung;
import de.htw.wahlomat.repository.AussageRepository;
import de.htw.wahlomat.repository.WaehlerRepository;
import de.htw.wahlomat.repository.WaehlerAussageBewertungRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.UUID;

// hier passiert eigentliche Logik für Wähler-Bewertug(prüfen,ob alles gültig ist und dann in DB speichern)
@Service
public class WaehlerAussageBewertungService {

    private final WaehlerAussageBewertungRepository bewertungRepository;
    private final WaehlerRepository waehlerRepository;
    private final AussageRepository aussageRepository;

    @Autowired
    public WaehlerAussageBewertungService(
            WaehlerAussageBewertungRepository bewertungRepository,
            WaehlerRepository waehlerRepository,
            AussageRepository aussageRepository
    ) {
        this.bewertungRepository = bewertungRepository;
        this.waehlerRepository = waehlerRepository;
        this.aussageRepository = aussageRepository;
    }

    // speichert Bewertung eines Wählers für eine einzelne Aussage
    public WaehlerAussageBewertung speichereBewertung(WaehlerAussageBewertungRequest request) {
        UUID waehlerId = request.getWaehlerId();
        UUID aussageId = request.getAussageId();
        int punkte = request.getPunkte();

        // 1. Punkte prüfen (1 bis 10)
        if (punkte < 0 || punkte > 10) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Punkte müssen zwischen 0 und 10 liegen."
            );
        }

        // 2. Prüfen,ob Wähler existiert
        Waehler waehler = waehlerRepository.findById(waehlerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Wähler nicht gefunden."
                ));

        // 3. Prüfen,ob Aussage existiert
        Aussage aussage = aussageRepository.findById(aussageId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aussage nicht gefunden."
                ));

        // 4. Prüfen,ob dieser Wähler diese Aussage schon bewertet hat
        var vorhandeneBewertungOpt =
                bewertungRepository.findByWaehler_IdAndAussage_Id(waehlerId, aussageId);

        if (vorhandeneBewertungOpt.isPresent()) {
            // Wähler hat diese Aussage schon bewertet,dann Punkte aktualisieren
            WaehlerAussageBewertung vorhandeneBewertung = vorhandeneBewertungOpt.get();
            vorhandeneBewertung.setPunkte(punkte);
            return bewertungRepository.save(vorhandeneBewertung);
        }

        // 5.Bewertung anlegen und speichern
        WaehlerAussageBewertung neueBewertung =
                new WaehlerAussageBewertung(waehler, aussage, punkte);

        return bewertungRepository.save(neueBewertung);
    }
}

