package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.GremiumAntwort;
import de.htw.wahlomat.model.Gremium;
import de.htw.wahlomat.service.GremiumService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Dieser Controller stellt einen Endpunkt bereit, um alle Gremien abzurufen.
// Er nutzt den GremiumService, um die Daten aus der Datenbank zu holen.
@RestController
// Alle Endpunkte in diesem Controller beginnen mit /api
@RequestMapping("/api")
public class GremiumController {

    // Der Service wird hier ueber den Konstruktor eingefuegt
    private final GremiumService gremiumService;

    // Spring ruft diesen Konstruktor auf und uebergibt den Service
    public GremiumController(GremiumService gremiumService) {
        this.gremiumService = gremiumService;
    }

    // Liefert eine Liste aller Gremien als JSON-Antwort
    // Die eigentliche Logik ist im Service versteckt
    @GetMapping("/gremien")
    public ResponseEntity<List<GremiumAntwort>> getAllGremien() {
        // Hole alle Gremien vom Service und gib sie als HTTP 200 OK zurueck
        return ResponseEntity.ok(gremiumService.getAllGremien());
    }
}