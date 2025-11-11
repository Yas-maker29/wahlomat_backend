package de.htw.wahlomat.controller;

import de.htw.wahlomat.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
public class LoginController {

    private final LoginService loginService;

    @Autowired
    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }


    public static class LoginRequest {
        public String email;
        public String passwort;
    }

    @PostMapping
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        boolean success = loginService.login(request.email, request.passwort);
        if (success) {
            // 200 OK
            return ResponseEntity.ok("Anmeldung erfolgreich!");
        } else {
            // 401 Unauthorized – falsche E-Mail oder Passwort
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Ungültige E-Mail oder falsches Passwort.");
        }
    }
}

