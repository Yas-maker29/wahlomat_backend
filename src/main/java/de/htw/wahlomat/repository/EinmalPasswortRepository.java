package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.EinmalPasswort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EinmalPasswortRepository extends JpaRepository<EinmalPasswort, String> {
    boolean existsByCodeAndAktivTrue(String code);

}

