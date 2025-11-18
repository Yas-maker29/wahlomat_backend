package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.AussageAntwort;
import de.htw.wahlomat.dto.AussageErstellenAnfrage;
import de.htw.wahlomat.service.AussageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@CrossOrigin // erlaubt Zugriff vom Frontend (z.B. Angular auf Port 4200)
public class AussageController {

    private final AussageService aussageService;

    public AussageController(AussageService aussageService) {
        this.aussageService = aussageService;
    }

    // Neue Aussage für einen Admin erstellen

    @PostMapping("/admins/{adminId}/aussagen")
    public AussageAntwort erstelleAussage(
            @PathVariable UUID adminId,
            @RequestBody AussageErstellenAnfrage anfrage) {

        return aussageService.erstelleAussage(adminId, anfrage);
    }

    // Alle Aussagen (von allen Admins) anzeigen – in Admin-Profil
    // GET /api/aussagen
    @GetMapping("/aussagen")
    public List<AussageAntwort> alleAussagen() {
        return aussageService.holeAlleAussagen();
    }

    // Aussage löschen – jeder Admin darf jede Aussage löschen
    // DELETE /api/aussagen/{id}
    @DeleteMapping("/aussagen/{id}")
    public void loescheAussage(@PathVariable UUID id) {
        aussageService.loescheAussage(id);
    }
}
