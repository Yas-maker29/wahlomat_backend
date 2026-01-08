package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.WahllisteRequest;
import de.htw.wahlomat.dto.WahllisteResponse;
import de.htw.wahlomat.model.Wahlliste;
import de.htw.wahlomat.repository.WahllisteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WahllistenService {

    private final WahllisteRepository repository;

    public WahllistenService(WahllisteRepository repository) {
        this.repository = repository;
    }

    public UUID create(WahllisteRequest request) {
        Wahlliste wahlliste =
                new Wahlliste(request.getListenname(), request.getGremiumId());
        return repository.save(wahlliste).getId();
    }

    public List<WahllisteResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(w -> new WahllisteResponse(w.getId(), w.getListenname()))
                .toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Wahlliste nicht gefunden");
        }
        repository.deleteById(id);
    }
}
