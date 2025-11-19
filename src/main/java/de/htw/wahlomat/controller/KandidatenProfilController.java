package de.htw.wahlomat.controller;

import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.repository.KandidatenRepository;
import de.htw.wahlomat.service.KandidatenService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/profil/kandidaten")
public class KandidatenProfilController {

    private final KandidatenRepository kandidatenRepository;
    private final KandidatenService kandidatenService;

    public KandidatenProfilController(KandidatenRepository kandidatenRepository,KandidatenService kandidatenService) {
        this.kandidatenRepository = kandidatenRepository;
        this.kandidatenService = kandidatenService;
    }

    // GET /api/profil/kandidaten/{id}/name
    @GetMapping("/{id}/name")
    /*das Frontend ruft die URL auf (es kommt nichts von außen,weil GET und nicht POST-Endpunkt)
    die id steht in Klammern, weil hier immer die passende Kandidaten-ID eingetragen wird,
    die sich das Frontend beim Login gemerkt hat
     */
    public ResponseEntity<?> holeNamen(@PathVariable String id) {//@PathVariable String id holt aus URL die ID und speichert in den String id
        UUID idTypUUID = UUID.fromString(id);
        return kandidatenRepository.findById(idTypUUID)//gibt passendes Kandidaten-Objekt zurueck anhand der ID
                .map(kandidat -> ResponseEntity.ok(
                        Map.of(
                                "vorname", kandidat.getVorname(),
                                "nachname", kandidat.getNachname()
                        )
                ))
                .orElseGet(() -> ResponseEntity.status(404).body(
                        Map.of("fehler", "Kandidat nicht gefunden") // falls kein Kandidaten zur ID gefunden wird, gibt es eien Fehlermeldung
                ));
    }

    // POST /api/profil/kandidaten/{id}/freitext
@PostMapping("/{id}/freitext")
/* Erweiterung von Erdelina Zenuni (Freitext-Feld):
   - wird vom Frontend aufgerufen, wenn der Kandidat seinen Profil-Freitext speichert
   - in {id} steht die Kandidaten-ID, die das Frontend nach dem Login kennt
   - der Text kommt als Request-Parameter "freitext" aus dem Formular
   - Freitext darf nur einmal gesetzt werden,wenn schon Text vorhanden ist,
     gebe ich Status 409 zurück
 */
public ResponseEntity<?> setzeFreitext(
        @PathVariable String id,
        @RequestParam
        @NotBlank(message = "Freitext darf nicht leer sein") String freitext
) {
    UUID kandidatId;
    try {
        kandidatId = UUID.fromString(id);
    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
    }

    try {
        Optional<Kandidat> kandidatOpt = kandidatenService.setzeFreitextEinmalig(kandidatId, freitext);

        if (kandidatOpt.isEmpty()) {
            return ResponseEntity.status(404)
                    .body(Map.of(
                            "ok", false,
                            "message", "Kein Kandidat mit dieser ID gefunden"
                    ));
        }

        return ResponseEntity.ok(Map.of(
                "ok", true,
                "freitext", kandidatOpt.get().getFreitext()
        ));

    } catch (IllegalStateException e) {
        return ResponseEntity.status(409)
                .body(Map.of(
                        "ok", false,
                        "message", "Freitext kann nur einmal gesetzt werden"
                ));
    }
}

    // GET /api/profil/kandidaten/{id}/freitext
@GetMapping("/{id}/freitext")
/* Erweiterung von Erdelina Zenuni (Freitext-Feld):
   - wird vom Frontend aufgerufen, um den gespeicherten Profil-Freitext zu laden
   - in {id} steht wieder die Kandidaten-ID aus dem Login
   - wenn noch kein Freitext vorhanden ist, schicke ich Status 404 zurück
 */
public ResponseEntity<?> holeFreitext(@PathVariable String id) {
    UUID kandidatId;
    try {
        kandidatId = UUID.fromString(id);
    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
    }

    Optional<String> freitextOpt = kandidatenService.holeFreitextNachId(kandidatId);

    if (freitextOpt.isEmpty() || freitextOpt.get() == null || freitextOpt.get().isBlank()) {
        return ResponseEntity.status(404)
                .body(Map.of(
                        "ok", false,
                        "message", "Kein Freitext für diesen Kandidaten vorhanden"
                ));
    }

    return ResponseEntity.ok(Map.of(
            "ok", true,
            "freitext", freitextOpt.get()
    ));
}

}


