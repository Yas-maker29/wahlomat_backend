package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.KandidatListenDto;
import de.htw.wahlomat.service.WahllistenKandidatenService;
import org.springframework.web.bind.annotation.*;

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
}
