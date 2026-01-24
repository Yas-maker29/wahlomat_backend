package de.htw.wahlomat.controller;

import de.htw.wahlomat.repository.FachbereichRepository;
import de.htw.wahlomat.model.Fachbereich;
import de.htw.wahlomat.dto.KandidatenProfilDto;
import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.repository.KandidatenRepository;
import de.htw.wahlomat.service.KandidatProfilbildService;
import de.htw.wahlomat.service.KandidatenService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/profil/kandidaten")
public class KandidatenProfilController {

    private final KandidatenRepository kandidatenRepository;
    private final KandidatenService kandidatenService;
    private final KandidatProfilbildService profilbildService;
    private final FachbereichRepository fachbereichRepository;

    public KandidatenProfilController(
            KandidatenRepository kandidatenRepository,
            KandidatenService kandidatenService,
            KandidatProfilbildService profilbildService,
            FachbereichRepository fachbereichRepository
    ) {
        this.kandidatenRepository = kandidatenRepository;
        this.kandidatenService = kandidatenService;
        this.profilbildService = profilbildService;
        this.fachbereichRepository = fachbereichRepository;
    }

    // ================== NAME ==================
    // GET /api/profil/kandidaten/{id}/name
    @GetMapping("/{id}/name")
    /*das Frontend ruft die URL auf (es kommt nichts von außen,weil GET und nicht POST-Endpunkt)
    die id steht in Klammern, weil hier immer die passende Kandidaten-ID eingetragen wird,
    die sich das Frontend beim Login gemerkt hat
     */

    //HOLT VORNAME UND NACHNAME VON ID
    public ResponseEntity<?> holeNamen(@PathVariable String id) {//@PathVariable String id holt aus URL die ID und speichert in den String id
        UUID idTypUUID;
        try {

            idTypUUID = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("fehler", "Ungültige Kandidaten-ID"));
        }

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

    // Freitext:
// POST /api/profil/kandidaten/{id}/freitext
    @PostMapping("/{id}/freitext")
    /* Erweiterung von Erdelina Zenuni (Freitext-Feld):
   - wird vom Frontend aufgerufen, wenn der Kandidat seinen Profil-Freitext speichert
   - in {id} steht die Kandidaten-ID, die das Frontend nach dem Login kennt
   - der Text kommt als Request-Parameter "freitext" aus dem Formular
   - Freitext darf nur einmal gesetzt werden,wenn schon Text vorhanden ist,
     gebe ich Status 409 zurück
 */
//SERVICE ERLAUBT NUR EINMAL FREITEXT SCHREIBEN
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
//WENN FREITEXT LEER IST DANN 404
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

    // PROFILBILD HOCHLADEN:

    @PostMapping("/{id}/profilbild")
    public ResponseEntity<?> uploadProfilbild(
            @PathVariable("id") String id,//aus URL wir ID rausgelesen
            @RequestParam("datei") MultipartFile datei//gesendetes bild wird in datei gespeichert.MultipartFile ist der spring typ fuer dateien
    ) {
        //id(String) wird versucht in UUID umzuwandeln und in kandidatenID gespeichert
        UUID kandidatId;
        try {
            kandidatId = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
        }

        // prueft ob datei da ist und ob diese leer ist
        if (datei == null || datei.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Keine Datei hochgeladen"));
        }

        // prueft was fuer eine dateityp es ist. soll image sein
        String contentType = datei.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Nur Bilddateien sind erlaubt"));
        }

        try {
            profilbildService.speichereProfilbild(kandidatId, datei);//speichert bild

            return ResponseEntity.ok(
                    Map.of(
                            "ok", true,
                            "message", "Profilbild erfolgreich hochgeladen."
                    )
            );
            //Fehler, wenn kandidat nicht gefunden wurde
        } catch (IllegalArgumentException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("ok", false, "message", e.getMessage()));
        } catch (IOException e) {//z.b.falls Festplatte voll(kein speicherplatz
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("ok", false, "message", "Profilbild konnte nicht gespeichert werden."));
        }
    }

    // PROFILBILD LADEN:

    @GetMapping("/{id}/profilbild")
    public ResponseEntity<?> getProfilbild(@PathVariable String id) {
        UUID kandidatId;
        try {
            kandidatId = UUID.fromString(id);//id:String in UUID umwandeln, damit spaeter mit kandidaten verglichen werden kann
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of(
                            "ok", false,
                            "message", "Ungültige Kandidaten-ID"
                    ));
        }

        try {
            // wenn ein bild da ist wird es geladen
            Optional<Resource> bildOpt = profilbildService.ladeProfilbild(kandidatId);

            if (bildOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                                "ok", false,
                                "message", "Kein Profilbild für diesen Kandidaten gefunden"
                        ));
            }

            Resource bild = bildOpt.get();//wird in bild gepeichert

            // 3. datei-Type bestimmen damit Browser anzeigen kann, pfad erkennen von datei
            String contentType = Files.probeContentType(Paths.get(bild.getFile().getAbsolutePath()));
            if (contentType == null) {
                contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .body(bild);

        } catch (IllegalArgumentException e) {//falls id zu keinem kandidaten passt
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "ok", false,
                            "message", e.getMessage()
                    ));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "ok", false,
                            "message", "Fehler beim Lesen des Profilbildes"
                    ));
        }
    }

    // PROFILBILD LÖSCHEN :

    @DeleteMapping("/{id}/profilbild")
    public ResponseEntity<?> deleteProfilbild(@PathVariable String id) {
        UUID kandidatId;
        try {
            kandidatId = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
        }

        try {//Profilbild wird durch Kandidaten-ID gefunden
            profilbildService.loescheProfilbild(kandidatId);
            return ResponseEntity.ok(
                    Map.of(
                            "ok", true,
                            "message", "Profilbild wurde gelöscht."
                    )
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", e.getMessage()));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("ok", false, "message", "Profilbild konnte nicht gelöscht werden."));
        }
    }

    // POST /api/profil/kandidaten/{id}/matrikelnummer
    // setzt die Matrikelnummer einmalig für einen Kandidaten

    @PostMapping("/{id}/matrikelnummer")
    public ResponseEntity<?> setzeMatrikelnummer(@PathVariable String id,
                                                 @RequestParam String matrikelnummer) {
        UUID kandidatId;
        try {
            kandidatId = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
        }
        try {
            kandidatenService.setzeMatrikelnummerEinmalig(kandidatId, matrikelnummer);
            return ResponseEntity.ok(Map.of("ok", true, "matrikelnummer", matrikelnummer));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(409).body(Map.of("ok", false, "message", e.getMessage()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("ok", false, "message", e.getMessage()));
        }
    }

    // GET /api/profil/kandidaten/{id}/matrikelnummer
    // liefert die gespeicherte Matrikelnummer eines Kandidaten
    @GetMapping("/{id}/matrikelnummer")
    public ResponseEntity<?> holeMatrikelnummer(@PathVariable String id) {
        UUID kandidatId;
        try {
            kandidatId = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
        }

        return kandidatenRepository.findById(kandidatId)
                .map(k -> {
                    String matrikelnummer = k.getMatrikelnummer();
                    if (matrikelnummer == null || matrikelnummer.isBlank()) {
                        return ResponseEntity.status(409)
                                .body(Map.of(
                                        "ok", false,
                                        "message", "Matrikelnummer noch nicht gesetzt"
                                ));
                    }
                    return ResponseEntity.ok(Map.of(
                            "ok", true,
                            "matrikelnummer", matrikelnummer
                    ));
                })
                .orElseGet(() -> ResponseEntity.status(404)
                        .body(Map.of("ok", false, "message", "Kandidat nicht gefunden")));
    }

    // POST /api/profil/kandidaten/{id}/studiengang
    // setzt den Studiengang für einen Kandidaten
    @PostMapping("/{id}/studiengang")
    public ResponseEntity<?> setzeStudiengang(@PathVariable String id,
                                              @RequestParam String studiengang) {
        UUID kandidatId;
        try {
            kandidatId = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
        }
        try {
            kandidatenService.setzeStudiengang(kandidatId, studiengang);
            return ResponseEntity.ok(Map.of("ok", true, "studiengang", studiengang));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("ok", false, "message", e.getMessage()));
        }
    }
    // GET /api/profil/kandidaten/{id}/studiengang
    @GetMapping("/{id}/studiengang")
    public ResponseEntity<?> holeStudiengang(@PathVariable String id) {
        UUID kandidatId;
        try {
            kandidatId = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
        }

        return kandidatenRepository.findById(kandidatId)
                .map(k -> {
                    String studiengang = k.getStudiengang();
                    if (studiengang == null || studiengang.isBlank()) {
                        return ResponseEntity.status(409)
                                .body(Map.of(
                                        "ok", false,
                                        "message", "Studiengang noch nicht gesetzt"
                                ));
                    }
                    return ResponseEntity.ok(Map.of(
                            "ok", true,
                            "studiengang", studiengang
                    ));
                })
                .orElseGet(() -> ResponseEntity.status(404)
                        .body(Map.of("ok", false, "message", "Kandidat nicht gefunden")));
    }

    // POST /api/profil/kandidaten/{id}/fachbereich
    // verknüpft Kandidaten mit einem Fachbereich über dessen ID
    @PostMapping("/{id}/fachbereich")
    public ResponseEntity<?> setzeFachbereich(@PathVariable String id, @RequestParam UUID fachbereichId) {
        UUID kandidatId;
        try {
            kandidatId = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
        }
        try {
            kandidatenService.setzeFachbereich(kandidatId, fachbereichId);
            return ResponseEntity.ok(Map.of("ok", true, "fachbereichId", fachbereichId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("ok", false, "message", e.getMessage()));
        }
    }
    // GET /api/profil/kandidaten/{id}/fachbereich
    @GetMapping("/{id}/fachbereich")
    public ResponseEntity<?> holeFachbereich(@PathVariable String id) {
        UUID kandidatId;
        try {
            kandidatId = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("ok", false, "message", "Ungültige Kandidaten-ID"));
        }

        return kandidatenRepository.findById(kandidatId)
                .map(k -> {
                    UUID fachbereichId = k.getFachbereichId();
                    if (fachbereichId == null) {
                        return ResponseEntity.status(409)
                                .body(Map.of(
                                        "ok", false,
                                        "message", "Fachbereich noch nicht gesetzt"
                                ));
                    }
                    return ResponseEntity.ok(Map.of(
                            "ok", true,
                            "fachbereichId", fachbereichId
                    ));
                })
                .orElseGet(() -> ResponseEntity.status(404)
                        .body(Map.of("ok", false, "message", "Kandidat nicht gefunden")));
    }

    // Loescht einen Kandidaten anhand seiner ID vollstaendig aus dem System
    @DeleteMapping("/admin/kandidaten/{kandidatId}")
    public ResponseEntity<Void> deleteKandidat(@PathVariable UUID kandidatId) {
        kandidatenService.deleteKandidatKomplett(kandidatId);
        return ResponseEntity.noContent().build(); // Erfolgreiche Loeschung ohne Rueckgabewert
    }

    // Gibt das Profil eines Kandidaten als DTO zurueck, basierend auf der angegebenen ID
    @GetMapping("/admin/kandidaten/{kandidatId}/profil")
    public ResponseEntity<KandidatenProfilDto> getProfil(@PathVariable UUID kandidatId) {
        // Suche den Kandidaten in der Datenbank; wirf 404-Fehler, falls nicht gefunden
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kandidat nicht gefunden"));

        // Setze den vollstaendigen Namen aus Vorname und Nachname zusammen
        String name = kandidat.getVorname() + " " + kandidat.getNachname();
        // Hole den optionalen Freitext des Kandidaten
        String text = kandidat.getFreitext();

        // Fachbereichsnamen laden
        String fachbereichName = null;
        if (kandidat.getFachbereichId() != null) {
            // Hole den Namen aus der Fachbereich-Tabelle
            Optional<Fachbereich> fachbereichOpt = fachbereichRepository.findById(kandidat.getFachbereichId());
            fachbereichName = fachbereichOpt.map(Fachbereich::getName).orElse(null);
        }
        // Erstelle ein DTO-Objekt mit den relevanten Profildaten
        KandidatenProfilDto dto = new KandidatenProfilDto(
                name,
                text,
                kandidat.getMatrikelnummer(),
                kandidat.getStudiengang(),
                fachbereichName
        );

        return ResponseEntity.ok(dto); // Gebe das Profil-DTO mit HTTP-Status 200 zurueck
    }

    // Loescht den Freitext eines Kandidaten (Admin-Zugriff)
    @DeleteMapping("/admin/kandidaten/{kandidatId}/freitext")
    public ResponseEntity<Void> adminLoescheFreitext(@PathVariable UUID kandidatId) {
        kandidatenService.loescheFreitext(kandidatId);
        return ResponseEntity.noContent().build();
    }
}
