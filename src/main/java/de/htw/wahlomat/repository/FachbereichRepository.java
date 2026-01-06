package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.Fachbereich;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FachbereichRepository extends JpaRepository<Fachbereich, UUID> {
   //so wird doppelte name angefangen
    Optional<Fachbereich> findByName(String name);
}
