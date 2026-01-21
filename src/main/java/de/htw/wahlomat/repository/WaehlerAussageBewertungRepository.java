package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.WaehlerAussageBewertung;
import de.htw.wahlomat.model.WaehlerAussageBewertungId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface WaehlerAussageBewertungRepository
        extends JpaRepository<WaehlerAussageBewertung, WaehlerAussageBewertungId> {

    //mit dieser Methode können wir prüfen,ob Wähler diese Aussage schon einmal bewertet hat
    Optional<WaehlerAussageBewertung> findByWaehler_IdAndAussage_Id(UUID waehlerId, UUID aussageId);
    List<WaehlerAussageBewertung> findAllByWaehler_Id(UUID waehlerId);

}
