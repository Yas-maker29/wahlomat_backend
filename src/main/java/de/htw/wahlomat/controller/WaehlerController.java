package de.htw.wahlomat.controller;

import de.htw.wahlomat.model.Waehler;
import de.htw.wahlomat.repository.WaehlerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

//Controller damit jeder Wähler eine eigene ID bekommt
// Frontend ruft diesen Endpunkt auf,wenn Wähler Wahl-O-Maten startet
@RestController
@RequestMapping("/waehler")
public class WaehlerController {

    private final WaehlerRepository waehlerRepository;

    @Autowired
    public WaehlerController(WaehlerRepository waehlerRepository) {
        this.waehlerRepository = waehlerRepository;
    }

    // POST /waehler
    // legt neuen Wähler-Eintrag in DB an und gibt dazugehörige waehlerId zurück
    // diese ID wird später bei Bewertungen mitgeschickt
    @PostMapping
    public ResponseEntity<WaehlerIdResponse> createWaehler() {

        // neuen Wähler ohne ID anlegen,Hibernate setzt die ID automatisch
        Waehler waehler = new Waehler();

        //in DB speichern (dabei wird die UUID erzeugt)
        waehlerRepository.save(waehler);

        // // jetzt hat Wähler-Eintrag eine gültige ID
        UUID id = waehler.getId();

        // ID in Antwort zurückgeben an Frontend
        WaehlerIdResponse response = new WaehlerIdResponse(id);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // kleine Hilfsklasse für Antwort
    public static class WaehlerIdResponse {
        private UUID waehlerId;

        public WaehlerIdResponse(UUID waehlerId) {
            this.waehlerId = waehlerId;
        }

        public UUID getWaehlerId() {
            return waehlerId;
        }

        public void setWaehlerId(UUID waehlerId) {
            this.waehlerId = waehlerId;
        }
    }
}
