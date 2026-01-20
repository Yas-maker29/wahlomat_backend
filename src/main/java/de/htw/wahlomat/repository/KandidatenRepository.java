package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.Kandidat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;
import java.util.List;

/*
 * verbindung zur DB
 *
 * Spring Data JPA erstellt automatisch alle Standardmethoden:
 * - speichern (save)
 * - finden (findById, findAll)
 * - löschen (deleteById)
 * - zählen (count)

 * im KandidatenService rufen wir die Methode save auf, um das Kandidaten-Objekt in der DB zu speichern
 */
public interface KandidatenRepository extends JpaRepository<Kandidat, UUID> {

    Optional<Kandidat> findByEmail(String email);
    /*
    diese methode gibt ein lehres optional-objekt an die KandidatenService-klasse zurueck, wenn die email
    noch nicht in der DB existiert.
     */

    //genutzt um zu prüfen ob eine matrikelnummer chon vergeben wird
    Optional<Kandidat> findByMatrikelnummer(String matrikelnummer);

    List<Kandidat> findAllByOrderByNachnameAscVornameAsc();
}
