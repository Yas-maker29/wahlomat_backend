package de.htw.wahlomat.controller;

import de.htw.wahlomat.repository.KandidatenRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/profil/kandidaten")
public class KandidatenProfilController {

    private final KandidatenRepository kandidatenRepository;

    public KandidatenProfilController(KandidatenRepository kandidatenRepository) {
        this.kandidatenRepository = kandidatenRepository;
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
}
