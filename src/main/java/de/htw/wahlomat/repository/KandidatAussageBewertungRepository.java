package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.KandidatAussageBewertung;
import de.htw.wahlomat.model.KandidatAussageBewertungId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface KandidatAussageBewertungRepository extends JpaRepository<KandidatAussageBewertung, KandidatAussageBewertungId> {

    /**
     * Findet eine Bewertung anhand der IDs von Kandidat und Aussage.
     * Dies wird für die Eindeutigkeitsprüfung benötigt.
     */
    Optional<KandidatAussageBewertung> findByKandidatIdAndAussageId(UUID kandidatId, UUID aussageId);
    List<KandidatAussageBewertung> findAllByKandidat_Id(UUID kandidatId);

    // Loescht alle Eintraege, die der angegebenen Kandidat-ID zugeordnet sind
    void deleteByKandidatId(UUID kandidatId);

}
