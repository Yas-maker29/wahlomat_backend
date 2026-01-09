package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.FehlerAntwort;
import de.htw.wahlomat.service.WahllisteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/wahlliste" )
public class WahllisteController {

    private final WahllisteService wahllisteService;

    public WahllisteController(WahllisteService wahllisteService) {
        this.wahllisteService = wahllisteService;
    }

    @PostMapping("/{wahllisteId}/kandidat/{kandidatId}")
    public ResponseEntity<FehlerAntwort> fuegeKandidatHinzu(
            @PathVariable UUID wahllisteId,
            @PathVariable UUID kandidatId
    ) {
        try {
            wahllisteService.fuegeKandidatZuListeHinzu(wahllisteId, kandidatId);
            return ResponseEntity.ok(new FehlerAntwort(true, "Kandidat erfolgreich zur Wahlliste hinzugefügt."));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new FehlerAntwort(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new FehlerAntwort(false, "Ein interner Fehler ist aufgetreten."));
        }
    }

    @GetMapping("/{wahllisteId}/kandidaten")
public ResponseEntity<?> holeKandidaten(@PathVariable UUID wahllisteId) {
    return ResponseEntity.ok(wahllisteService.holeKandidatenVonListe(wahllisteId));
}

@DeleteMapping("/{wahllisteId}/kandidat/{kandidatId}")
public ResponseEntity<FehlerAntwort> entferneKandidat(@PathVariable UUID wahllisteId, @PathVariable UUID kandidatId) {
    try {
        wahllisteService.entferneKandidatVonListe(wahllisteId, kandidatId);
        return ResponseEntity.ok(new FehlerAntwort(true, "Kandidat erfolgreich von der Wahlliste entfernt."));
    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(new FehlerAntwort(false, e.getMessage()));
    }
}

}
