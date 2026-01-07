package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.Gremium;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

// Dieses Repository bietet Standard-Methoden zum Zugriff auf die Gremium-Tabelle.
public interface GremiumRepository extends JpaRepository<Gremium, UUID> {

    // Eigene Methode, um ein Gremium anhand seines Namens zu finden.
    // Gibt Optional zurueck, weil es sein kann, dass kein Gremium mit diesem Namen existiert.
    Optional<Gremium> findByName(String name);
}