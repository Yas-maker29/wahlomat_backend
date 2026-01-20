package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.WahllisteRequest;
import de.htw.wahlomat.dto.WahllisteResponse;
import de.htw.wahlomat.model.Wahlliste;
import de.htw.wahlomat.model.Gremium;
import de.htw.wahlomat.model.Fachbereich;
import de.htw.wahlomat.repository.WahllisteRepository;
import de.htw.wahlomat.repository.GremiumRepository;
import de.htw.wahlomat.repository.FachbereichRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WahllistenService {

    private final WahllisteRepository wahllisteRepository;
    private final GremiumRepository gremiumRepository;
    private final FachbereichRepository fachbereichRepository;

    public WahllistenService(
            WahllisteRepository wahllisteRepository,
            GremiumRepository gremiumRepository,
            FachbereichRepository fachbereichRepository
    ) {
        this.wahllisteRepository = wahllisteRepository;
        this.gremiumRepository = gremiumRepository;
        this.fachbereichRepository = fachbereichRepository;
    }

    // CREATE
    public UUID create(WahllisteRequest request) {
        Gremium gremium = gremiumRepository
                .findById(request.getGremiumId())
                .orElseThrow(() -> new IllegalArgumentException("Gremium nicht gefunden"));

        Fachbereich fachbereich = null;
        if (request.getFachbereichId() != null) {
            fachbereich = fachbereichRepository
                    .findById(request.getFachbereichId())
                    .orElseThrow(() -> new IllegalArgumentException("Fachbereich nicht gefunden"));
        }

        Wahlliste wahlliste = new Wahlliste(
                request.getListenname(),
                gremium,
                fachbereich
        );

        return wahllisteRepository.save(wahlliste).getId();
    }

    // READ
    public List<WahllisteResponse> getAll() {
        return wahllisteRepository.findAll()
                .stream()
                .map(w -> new WahllisteResponse(
                        w.getId(),
                        w.getListenname(),
                        w.getGremium().getName(),
                        w.getFachbereich() != null ? w.getFachbereich().getName() : null
                ))
                .toList();
    }



    // DELETE
    public void delete(UUID id) {
        if (!wahllisteRepository.existsById(id)) {
            throw new IllegalArgumentException("Wahlliste nicht gefunden");
        }
        wahllisteRepository.deleteById(id);
    }
}
