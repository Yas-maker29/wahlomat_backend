package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.Fachbereich;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FachbereichRepository extends JpaRepository<Fachbereich, UUID> {

  List<Fachbereich> findAllByOrderByNameAsc();
  }
