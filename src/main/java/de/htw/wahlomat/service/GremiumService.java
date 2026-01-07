package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.GremiumAntwort;
import de.htw.wahlomat.model.Gremium;
import de.htw.wahlomat.repository.GremiumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Dieser Service stellt die Logik zur Verfuegung, um alle Gremien abzurufen.
// Er wandelt die Datenbank-Objekte (Gremium) in DTOs (GremiumAntwort) um,
// damit beim Senden an das Frontend keine Hibernate-Probleme auftreten.
@Service
public class GremiumService {

    // Das Repository wird ueber den Konstruktor eingefuegt
    private final GremiumRepository gremiumRepository;

    public GremiumService(GremiumRepository gremiumRepository) {
        this.gremiumRepository = gremiumRepository;
    }

    // Liefert eine Liste aller Gremien als GremiumAntwort-Objekte
    // Fuer jedes Gremium-Entity wird ein passendes DTO erstellt
    // Wenn ein Gremium keinen Fachbereich hat, wird null fuer den Fachbereichsnamen gesetzt
    public List<GremiumAntwort> getAllGremien() {
        return gremiumRepository.findAll().stream()
                .map(g -> new GremiumAntwort(
                        g.getGremiumId(),
                        g.getName(),
                        g.getFachbereich() != null ? g.getFachbereich().getName() : null
                ))
                .toList();
    }
}