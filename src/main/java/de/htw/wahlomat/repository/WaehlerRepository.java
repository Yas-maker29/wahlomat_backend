package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.Waehler;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface WaehlerRepository extends JpaRepository<Waehler, UUID> {

    // diese Klasse brauchen wir, um später auf die Wähler-Tabelle zugreifen zu können,hier können wir z.B. einen Wähler suchen oder speichern
    // Spring macht den Code dafür automatisch im Hintergrund
}

