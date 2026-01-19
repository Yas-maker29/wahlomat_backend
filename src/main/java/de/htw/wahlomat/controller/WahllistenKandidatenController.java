package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.KandidatListenDto;
import de.htw.wahlomat.service.WahllistenKandidatenService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

@RestController //nimmt HTTP-Anfragen von FE an
@RequestMapping("/api/wahllisten")
public class WahllistenKandidatenController {

    private final WahllistenKandidatenService service;

    public WahllistenKandidatenController(WahllistenKandidatenService service) {
        this.service = service;
    }

    @GetMapping("/{wahllisteId}/kandidaten")//Endpunkt der reagiert
    public List<KandidatListenDto> getKandidatenVonWahlliste(
            @PathVariable UUID wahllisteId
            //@PathVariable liest WahllistenID aus URL und speichert string als UUID in wahllistenID
    ) {
        return service.getKandidatenVonWahlliste(wahllisteId);//uebergibt wahllistenID an service
    }
    @DeleteMapping("/{wahllisteId}/kandidaten/{kandidatId}")
    public ResponseEntity<Void> entferneKandidatVonWahlliste( //void weil der antwort body leer ist beim loeschen
            @PathVariable UUID wahllisteId,//holt id aus path und speichert als uuid in variable
            @PathVariable UUID kandidatId
    ) {
        service.entferneKandidatVonWahlliste(wahllisteId, kandidatId);//uebergibt an service di ids
        return ResponseEntity.noContent().build(); // 204 status ohne body ans FE
    }
}
