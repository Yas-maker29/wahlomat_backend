package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.FachbereichAntwort;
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


//hier liefert alle fachbereiche zb für auswahlfeld in die website dann
public List<FachbereichAntwort> holeAlle() {
    return fachbereichRepository.findAllByOrderByNameAsc().stream()
            .map(fb -> new FachbereichAntwort(fb.getId(), fb.getName()))
            .toList();
}
    //Liefert genau einen fachbereich für die id und wenn es die id nicht gibt 404 ausgegeben
    public FachbereichAntwort hole(UUID id) {
        Fachbereich fb = fachbereichRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Fachbereich nicht gefunden."));
        return new FachbereichAntwort(fb.getId(), fb.getName());
    }


}
