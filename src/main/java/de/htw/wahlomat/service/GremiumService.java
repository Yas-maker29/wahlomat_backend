package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.GremiumAntwort;
import de.htw.wahlomat.model.Gremium;
import de.htw.wahlomat.repository.GremiumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GremiumService {

    private final GremiumRepository gremiumRepository;

    public GremiumService(GremiumRepository gremiumRepository) {
        this.gremiumRepository = gremiumRepository;
    }

    // Liefert alle Gremien als DTOs (ohne Fachbereich)
    public List<GremiumAntwort> getAllGremien() {
        return gremiumRepository.findAll().stream()
                .map(g -> new GremiumAntwort(
                        g.getGremiumId(),
                        g.getName()
                ))
                .toList();
    }
}
