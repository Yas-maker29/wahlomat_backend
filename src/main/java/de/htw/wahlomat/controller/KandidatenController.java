package de.htw.wahlomat.controller;

import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.service.KandidatenService;
import jakarta.validation.constraints.Email; //um zu pruefen, ob der String eine gueltige Email und auch (HTW-Email) ist
import jakarta.validation.constraints.NotBlank;//zur pruefung, dass Feld nicht leer ist
import org.springframework.http.ResponseEntity; // damit mann HTTP-Antwort zurueck geben kann (Statuscode + z.B. Text)
import org.springframework.validation.annotation.Validated; // auch fuer Eingabepruefung
import org.springframework.web.bind.annotation.*;//Spring-Web-Annotationen, wie @RestController. Damit Java das erkennt

import de.htw.wahlomat.dto.FehlerAntwort;
import jakarta.validation.ConstraintViolation;//damit Spring ConstraintViolation-Objekt erzeugen kann
import jakarta.validation.ConstraintViolationException;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.Optional;



@RestController
@RequestMapping("/api")
@Validated // Aktiviert Eingabeprüfung
public class KandidatenController {

    private final KandidatenService kandidatenService;

    // Konstruktor :
    public KandidatenController(KandidatenService kandidatenService) {
        this.kandidatenService = kandidatenService;
    }

    // POST-Endpunkt:

 @PostMapping("/registrieren")//steht nach api in der URL um Methode aufzurufen
    public ResponseEntity<?> registriereKandidaten(//ResponseEntity(=Datentyp aus Spring der zurueck gegeben wird) ?(Atwort ist noch unbekannt:Antwort oder Fehlerantwort)
            /*im kopf der methode wird validierung geprüft. falls ungültig wird von Spring eine ConstraintViolationException geworfen.
            die methode wird nicht betreten und die Exception wird an Exceptionhandler weiter gereicht mit der message
             */
            @RequestParam @NotBlank(message = "Vorname darf nicht leer sein") String vorname,//@RequestParm holt Werte aus der HTTP-Anfrage und speichert in vorname. wert wird geprueft, dass nicht leer ist
            @RequestParam @NotBlank(message = "Nachname darf nicht leer sein") String nachname,
            @RequestParam @Email(message = "Bitte eine gültige E-Mail-Adresse angeben") String email,//prueft Email auf Format, aber nicht Existenz (hat ein @, steht etwas vor/nach dem @, gueltige Domain-Struktur z.B. .de)
            @RequestParam @NotBlank(message = "Passwort darf nicht leer sein") String passwort
    ) {
        // Zusatzprüfung: Nur HTW-Studenten-Mailadressen zulassen
        if (!email.endsWith("@student.htw-berlin.de")) {//endsWith:kontroliehrt, ob der String am Ende die angegebene Zeichenfolge hat
            return ResponseEntity
                    .badRequest()//satuscode 400 = fehlerhafte Anfrage
                    .body(new FehlerAntwort(false, "Bitte registrieren Sie sich mit Ihrer HTW-Email!"));//im body der Antwort wird ein Objekt der Klasse FehlerAntwort ausgegeben
        }

        try {
            Kandidat kandidat = kandidatenService.registriere(vorname, nachname, email, passwort);
            /*methode registriere erzeugt in Kandidatenservice neues Kandidaten Objekt
            prueft aber davor, ob Email schon zur registrierung benutzt wurde. falls ja, wirft methode Exception un es geht zu catch
            verschluesselt das passwort
            speichert Kandidaten-Objekt in DB
             */
            return ResponseEntity.ok(new FehlerAntwort(true, "Registrierung erfolgreich für " + kandidat.getEmail()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(409)
                    .body(new FehlerAntwort(false, e.getMessage())); //hier wird Nachricht aus der registriere-Methode ausgegeben(E-Mail-Adresse ist bereits registriert!)
        }
    }

    // POST-Endpunkt: Freitext eines Kandidaten einmalig setzen
    @PostMapping("/kandidaten/freitext")
    public ResponseEntity<?> setzeFreitext(
            @RequestParam @Email(message = "Bitte eine gültige E-Mail-Adresse angeben") String email,
            @RequestParam @NotBlank(message = "Freitext darf nicht leer sein") String freitext
    ) {
        try {
            // Freitext nur setzen,falls keiner vorhanden ist
            Optional<Kandidat> kandidatOpt = kandidatenService.setzeFreitextEinmalig(email, freitext);

            // Kein Kandidat zu dieser E-Mail gefunden
            if (kandidatOpt.isEmpty()) {
                return ResponseEntity.status(404)
                        .body(Map.of(
                                "ok", false,
                                "message", "Kein Kandidat mit dieser E-Mail gefunden"
                        ));
            }
            // Erfolgreich gesetzt
            return ResponseEntity.ok(Map.of(
                    "ok", true,
                    "freitext", kandidatOpt.get().getFreitext()
            ));

        } catch (IllegalStateException e) {
            // Freitext wurde schon gesetzt
            return ResponseEntity.status(409)
                    .body(Map.of(
                            "ok", false,
                            "message", "Freitext kann nur einmal gesetzt werden"
                    ));
        }
    }

    // GET-Endpunkt: Freitext eines Kandidaten lesen
    @GetMapping("/kandidaten/freitext")
    public ResponseEntity<?> holeFreitext(
            @RequestParam @Email(message = "Bitte eine gültige E-Mail-Adresse angeben") String email
    ) {
        // Freitext zur E-Mail holen
        Optional<String> freitextOpt = kandidatenService.holeFreitextNachEmail(email);

        // Kein Freitext vorhanden
        if (freitextOpt.isEmpty() || freitextOpt.get() == null || freitextOpt.get().isBlank()) {
            return ResponseEntity.status(404)
                    .body(Map.of(
                            "ok", false,
                            "message", "Kein Freitext für diesen Kandidaten vorhanden"
                    ));
        }

        // Freitext gefunden
        return ResponseEntity.ok(Map.of(
                "ok", true,
                "freitext", freitextOpt.get()
        ));
    }



    /* Fehlerbehandlung für Validierungsfehler:
    Eine ConstraintViolationException wird automatisch geworfen,
    wenn eine Eingabe gegen eine Validierungsregel (z. B. @NotBlank, @Email) verstößt
     */

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<FehlerAntwort> handleValidationExceptions(ConstraintViolationException ex) {

        String fehlertexte = ex.getConstraintViolations()//ex.getConstraintViolations() holt die fehler, die gemacht wurden
                .stream()//wandelt fehlerliste in stream um
                .map(ConstraintViolation::getMessage)//nimmt nur die fehlertexte aus der liste, also die message
                .collect(Collectors.joining("; "));//fuegt alle fehlehrtexte in einen String zusammen.message werden durch ; getrennt

        return ResponseEntity
                .badRequest()//status 400 zurueckeben(Fehler)
                .body(new FehlerAntwort(false, fehlertexte)); //gibt String mit fehler messaeges zurueck
    }
}


