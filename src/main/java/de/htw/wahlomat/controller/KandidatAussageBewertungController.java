package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.KandidatAussageBewertungRequest;
import de.htw.wahlomat.model.KandidatAussageBewertung;
import de.htw.wahlomat.service.KandidatAussageBewertungService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import de.htw.wahlomat.dto.KandidatBewertungDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/bewertungen" ) // Neuer Endpunkt-Pfad
public class KandidatAussageBewertungController {

    private final KandidatAussageBewertungService bewertungService;

    @Autowired
    public KandidatAussageBewertungController(KandidatAussageBewertungService bewertungService) {
        this.bewertungService = bewertungService;
    }

    // POST-Endpunkt zur Speicherung der Aussagenbewertung

    // request-body wird angenommen, an den Service übergeben, dieser speichert dann daraus eine neue Bewertung und
    // gibt anschliessend die gespeicherte Bewertung zusammen mit dem Status 'Created' zurück.

    @PostMapping
    public ResponseEntity<KandidatAussageBewertung> bewerteAussage(@RequestBody KandidatAussageBewertungRequest request) {
        KandidatAussageBewertung bewertung = bewertungService.speichereBewertung(request);
        return new ResponseEntity<>(bewertung, HttpStatus.CREATED);
    }

    @GetMapping("/kandidat/{kandidatId}")
    public ResponseEntity<List<KandidatBewertungDto>> holeBewertungen(@PathVariable UUID kandidatId) {
        return ResponseEntity.ok(bewertungService.holeBewertungenVonKandidat(kandidatId));
    }

}
