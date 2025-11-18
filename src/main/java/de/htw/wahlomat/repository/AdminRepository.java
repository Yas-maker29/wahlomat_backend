package de.htw.wahlomat.repository;

import de.htw.wahlomat.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AdminRepository extends JpaRepository<Admin, UUID> {

    Optional<Admin> findByEmail(String email);//sucht nach email in admin tabelle in DB
}

