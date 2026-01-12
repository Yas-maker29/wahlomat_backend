package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.WahllisteRequest;
import de.htw.wahlomat.dto.WahllisteResponse;
import de.htw.wahlomat.model.Wahlliste;
import de.htw.wahlomat.model.Gremium;
import de.htw.wahlomat.repository.WahllisteRepository;
import de.htw.wahlomat.repository.GremiumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service

public class WahllistenService {

    private final WahllisteRepository wahllisteRepository;
    private final GremiumRepository gremiumRepository;

    public WahllistenService(
            WahllisteRepository wahllisteRepository,
            GremiumRepository gremiumRepository
    ) {
        this.wahllisteRepository = wahllisteRepository;
        this.gremiumRepository = gremiumRepository;
    }

    public UUID create(WahllisteRequest request) {
        Gremium gremium = gremiumRepository
                .findById(request.getGremiumId())
                .orElseThrow(() -> new IllegalArgumentException("Gremium nicht gefunden"));

        Wahlliste wahlliste = new Wahlliste(
                request.getListenname(),
                gremium
        );

        return wahllisteRepository.save(wahlliste).getId();
    }


    public List<WahllisteResponse> getAll() {
        return wahllisteRepository.findAll()
                .stream()
                .map(w -> new WahllisteResponse(
                        w.getId(),
                        w.getListenname(),
                        w.getGremium().getName(),
                        w.getGremium().getFachbereich() != null
                                ? w.getGremium().getFachbereich().getName()
                                : null
                ))
                .toList();
    }

    public void delete(UUID id) {
        if (!wahllisteRepository.existsById(id)) {
            throw new IllegalArgumentException("Wahlliste nicht gefunden");
        }
        wahllisteRepository.deleteById(id);
    }
}
