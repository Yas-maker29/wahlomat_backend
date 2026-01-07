package de.htw.wahlomat.repository;



import de.htw.wahlomat.model.Wahlliste;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WahllisteRepository extends JpaRepository<Wahlliste, UUID> {
}

