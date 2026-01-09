package de.htw.wahlomat.service;

import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.model.WahllisteKandidat;
import de.htw.wahlomat.repository.*;
import org.springframework.stereotype.Service;
import java.util.List; 
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class WahllisteService {
    private final WahllisteRepository wahllisteRepository;
    private final WahllisteKandidatRepository wahllisteKandidatRepository;
    private final KandidatenRepository kandidatenRepository;

    public WahllisteService(WahllisteRepository wahllisteRepository, 
                            WahllisteKandidatRepository wahllisteKandidatRepository,
                            KandidatenRepository kandidatenRepository) {
        this.wahllisteRepository = wahllisteRepository;
        this.wahllisteKandidatRepository = wahllisteKandidatRepository;
        this.kandidatenRepository = kandidatenRepository;
    }

    public void fuegeKandidatZuListeHinzu(UUID wahllisteId, UUID kandidatId) {
        if (!wahllisteRepository.existsById(wahllisteId)) 
            throw new IllegalArgumentException("Wahlliste existiert nicht.");
        
        if (!kandidatenRepository.existsById(kandidatId)) 
            throw new IllegalArgumentException("Kandidat existiert nicht.");
        
        if (wahllisteKandidatRepository.findByWahllisteIdAndKandidatId(wahllisteId, kandidatId).isPresent())
            throw new IllegalArgumentException("Kandidat ist bereits auf dieser Liste.");

        wahllisteKandidatRepository.save(new WahllisteKandidat(wahllisteId, kandidatId));
    }

    public List<Kandidat> holeKandidatenVonListe(UUID wahllisteId) {
        List<WahllisteKandidat> verknuepfungen = wahllisteKandidatRepository.findByWahllisteId(wahllisteId);
        return verknuepfungen.stream()
                .map(v -> kandidatenRepository.findById(v.getKandidatId()).orElse(null))
                .filter(k -> k != null)
                .collect(Collectors.toList());
    }
    
    public void entferneKandidatVonListe(UUID wahllisteId, UUID kandidatId) {
        WahllisteKandidat verknuepfung = wahllisteKandidatRepository.findByWahllisteIdAndKandidatId(wahllisteId, kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat ist nicht auf dieser Liste."));
        wahllisteKandidatRepository.delete(verknuepfung);
    }
}
