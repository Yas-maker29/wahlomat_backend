package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.WahllisteKandidat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import java.util.Optional;
import java.util.List; 

@Repository
public interface WahllisteKandidatRepository extends JpaRepository<WahllisteKandidat, UUID> {
    
    Optional<WahllisteKandidat> findByWahllisteIdAndKandidatId(UUID wahllisteId, UUID kandidatId);
    
    List<WahllisteKandidat> findByWahllisteId(UUID wahllisteId);

    // Damit bekommt man alle bereits gewaehlten Wahllisten eines Kandidaten
    List<WahllisteKandidat> findByKandidatId(UUID kandidatId);
    List<WahllisteKandidat> findAllByWahllisteId(UUID wahllisteId);

    // Loescht Datensaetze anhand der Kandidat-ID
    void deleteByKandidatId(UUID kandidatId);

    boolean existsByKandidatId(UUID kandidatId);

}
