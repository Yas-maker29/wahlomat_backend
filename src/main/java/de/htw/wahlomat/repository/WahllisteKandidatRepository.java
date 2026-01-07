package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.WahllisteKandidat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import java.util.Optional;

@Repository
public interface WahllisteKandidatRepository extends JpaRepository<WahllisteKandidat, UUID> {
    Optional<WahllisteKandidat> findByWahllisteIdAndKandidatId(UUID wahllisteId, UUID kandidatId);
}
