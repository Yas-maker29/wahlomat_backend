package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.Wahlliste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface WahllisteRepository extends JpaRepository<Wahlliste, UUID> {}

