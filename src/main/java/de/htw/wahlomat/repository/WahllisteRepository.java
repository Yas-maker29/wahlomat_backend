package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.Wahlliste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import java.util.List;

@Repository
public interface WahllisteRepository extends JpaRepository<Wahlliste, UUID> {

    // Sucht alle Wahllisten, die einem bestimmten Fachbereich zugeordnet sind
    List<Wahlliste> findByFachbereich_Id(UUID fachbereichId);

    // Sucht alle globalen Wahllisten, die keinem Fachbereich zugeordnet sind (z. B. Kuratorium)
    List<Wahlliste> findByFachbereichIsNull();
    List<Wahlliste> findAllByGremium_GremiumId(UUID gremiumId);
}

