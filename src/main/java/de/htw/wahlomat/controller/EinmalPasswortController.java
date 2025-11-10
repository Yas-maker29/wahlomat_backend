package de.htw.wahlomat.controller;

import de.htw.wahlomat.service.EinmalPasswortService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/einmalpasswort")
public class EinmalPasswortController {

    private final EinmalPasswortService service;
    public EinmalPasswortController(EinmalPasswortService service) { this.service = service; }

    @PostMapping("/pruefen")
    public ResponseEntity<Map<String, Object>> pruefen(
            @RequestParam(name = "code", required = false) String code,
            @RequestBody(required = false) Map<String, String> body
    ) {
        if (code == null && body != null) code = body.get("code");
        if (code == null || code.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("ok", false, "meldung", "code fehlt"));
        }
        boolean ok = service.pruefe(code);
        return ok
                ? ResponseEntity.ok(Map.of("ok", true, "meldung", "OK"))
                : ResponseEntity.ok(Map.of("ok", false, "meldung", "Code ungültig oder inaktiv"));
    }
}
