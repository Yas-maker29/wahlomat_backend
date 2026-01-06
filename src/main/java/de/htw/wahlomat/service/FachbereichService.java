package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.FachbereichAntwort;
import de.htw.wahlomat.dto.FachbereichRequest;
import de.htw.wahlomat.model.Fachbereich;
import de.htw.wahlomat.repository.FachbereichRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class FachbereichService {

    private final FachbereichRepository fachbereichRepository;

    public FachbereichService(FachbereichRepository fachbereichRepository) {
        this.fachbereichRepository = fachbereichRepository;
    }

    //erstellt einen neuen fachbereich und prüft dass name nich leer ist oder schon existiert
    public FachbereichAntwort erstelle(FachbereichRequest anfrage) {
        String name = anfrage.name();

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name darf nicht leer sein.");
        }

        if (fachbereichRepository.findByName(name).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Fachbereich existiert bereits.");
        }

        Fachbereich fb = fachbereichRepository.save(new Fachbereich(name));
        return new FachbereichAntwort(fb.getId(), fb.getName());
    }
//hier liefert alle fachbereiche zb für auswahlfeld in die website dann
    public List<FachbereichAntwort> holeAlle() {
        return fachbereichRepository.findAll().stream()
                .map(fb -> new FachbereichAntwort(fb.getId(), fb.getName()))
                .toList();
    }//Liefert genau einen fachbereich für die id und wenn es die id nicht gibt 404 ausgegeben
    public FachbereichAntwort hole(UUID id) {
        Fachbereich fb = fachbereichRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Fachbereich nicht gefunden."));
        return new FachbereichAntwort(fb.getId(), fb.getName());
    }


}
