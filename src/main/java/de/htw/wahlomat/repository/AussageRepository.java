package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.Aussage;
import de.htw.wahlomat.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AussageRepository extends JpaRepository<Aussage, UUID> {

    // wenn man  irgendwann alle Aussagen eines bestimmten Admins braucht.
    List<Aussage> findByAdmin(Admin admin);
}


