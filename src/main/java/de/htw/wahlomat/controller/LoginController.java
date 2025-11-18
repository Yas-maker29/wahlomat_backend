package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.LoginAntwort;//beschreibt, wie Antwort im Frontend aussehen soll
import de.htw.wahlomat.dto.LoginRequest;//hier ist der Body der Anfrage(email+passwort). wird in eigener Klasse gespeichert
import de.htw.wahlomat.service.LoginService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;//damit kann man HTTP-Antwort zurueck geben (Status), dazu kommt dann noch ein JSON-Objekt
import org.springframework.web.bind.annotation.*;//fuer alle REST-Annotationen

@RestController//macht Klasse zu REST-Controlle.Gibt automatisch JSON zurueck
@RequestMapping("/api")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {//Konstruktor
        this.loginService = loginService;
    }

    @PostMapping("/login")
    //Methode gibt ein ResponseEntity Atwort zurück(Also HTTP-Antwort(Status)+JSON-Objekt vom Typ LoginAntwort
    public ResponseEntity<LoginAntwort> login(@Valid @RequestBody LoginRequest request) {
        //Methode wird der Body aus Anfrage uebergeben (also LoginRequest) und geprueft: ist email gueltig und passwort nicht leer

        LoginAntwort antwort = loginService.login(request.getEmail(), request.getPasswort());
        //LoginService sucht Email in DB, vergleicht Passwort mit verschluesseltem Passwort in DB, sendet Antwort(Ok=true/fals)
        if (antwort.isOk()) {
            return ResponseEntity.ok(antwort);
        } else {
            return ResponseEntity.status(401).body(antwort);
        }
    }//status ok oder 401(ist HTTP-Atwort)+ antwort(ist der boddy) ergibt JSON-Atwort
}
