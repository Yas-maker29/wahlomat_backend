package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.FachbereichAntwort;
import de.htw.wahlomat.dto.FachbereichRequest;
import de.htw.wahlomat.service.FachbereichService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/fachbereiche")
public class FachbereichController {

    private final FachbereichService fachbereichService;

    public FachbereichController(FachbereichService fachbereichService) {
        this.fachbereichService = fachbereichService;
    }

    // POST /api/fachbereiche
    // legt einen neuen Fachbereich an (ID wird automatisch als UUID generiert)
    @PostMapping
    public FachbereichAntwort erstelle(@RequestBody FachbereichRequest anfrage) {
        return fachbereichService.erstelle(anfrage);
    }

    // GET /api/fachbereiche
    //liefert alle fahcbereichen
    @GetMapping
    public List<FachbereichAntwort> alle() {
        return fachbereichService.holeAlle();
    }
    // GET /api/fachbereiche/{id}
    // liefert genau einen Fachbereich über die id
    @GetMapping("/{id}")
    public FachbereichAntwort hole(@PathVariable UUID id) {
        return fachbereichService.hole(id);
    }
}
