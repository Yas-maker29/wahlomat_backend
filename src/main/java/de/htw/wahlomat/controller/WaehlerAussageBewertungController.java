package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.WaehlerAussageBewertungRequest;
import de.htw.wahlomat.model.WaehlerAussageBewertung;
import de.htw.wahlomat.service.WaehlerAussageBewertungService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//Controller stellt POST-Endpunkt für die Wähler-Bewertung bereit
@RestController
@RequestMapping("/waehler-bewertungen")  //URL für alle Wähler-Bewertungen
public class WaehlerAussageBewertungController {

    private final WaehlerAussageBewertungService bewertungService;

    @Autowired
    public WaehlerAussageBewertungController(WaehlerAussageBewertungService bewertungService) {
        this.bewertungService = bewertungService;
    }

    // POST-Endpunkt Wähler bewertet eine Aussage
    @PostMapping
    public ResponseEntity<Void> bewerteAussage(
            @RequestBody WaehlerAussageBewertungRequest request) {

        // Bewertung wird gespeichert (inkl.aller Prüfungen)
        bewertungService.speichereBewertung(request);

        //Status 201 wird zurückgeschickt
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

}
