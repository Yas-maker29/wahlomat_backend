package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.FehlerAntwort;
import de.htw.wahlomat.dto.WahllisteAntwort;
import de.htw.wahlomat.model.Wahlliste;
import de.htw.wahlomat.service.WahllisteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import de.htw.wahlomat.dto.KandidatWahllisteStatusAntwort;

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
    // GET-Endpunkt, um alle verfuegbaren Wahllisten fuer einen Kandidaten abzurufen
    // Es werden nur Wahllisten zurueckgegeben, die entweder zum Fachbereich des Kandidaten passen
    // oder keine Fachbereichsbindung haben (globale Listen, z. B. Kuratorium)
    // Wahllisten von Gremien, die der Kandidat bereits gewaehlt hat, werden ausgefiltert
    @GetMapping("/kandidaten/{kandidatId}/verfuegbare-wahllisten")
    public List<WahllisteAntwort> getVerfuegbareWahllisten(
            @PathVariable UUID kandidatId
    ) {
        // Die gesamte Logik zur Ermittlung der verfuegbaren Wahllisten liegt im Service
        // Dort wird geprueft: Fachbereich, globale Listen und bereits gewaehlte Gremien
        return wahllisteService.getVerfuegbareWahllisten(kandidatId);
    }
    @GetMapping("/{wahllisteId}")
    public ResponseEntity<?> holeWahlliste(@PathVariable UUID wahllisteId) {
        try {
            return ResponseEntity.ok(wahllisteService.holeWahllisteDetails(wahllisteId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new FehlerAntwort(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new FehlerAntwort(false, "Ein interner Fehler ist aufgetreten."));
        }
    }


    @GetMapping("/kandidaten/{kandidatId}/hat-wahlliste")
    public KandidatWahllisteStatusAntwort kandidatHatWahlliste(@PathVariable UUID kandidatId) {
        boolean hat = wahllisteService.kandidatHatMindestensEineWahlliste(kandidatId);
        return new KandidatWahllisteStatusAntwort(hat);
    }
}
