package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.FachbereichAntwort;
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
