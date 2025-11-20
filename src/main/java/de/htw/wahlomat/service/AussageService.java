package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.AussageErstellenAnfrage;
import de.htw.wahlomat.dto.AussageAntwort;
import de.htw.wahlomat.model.Admin;
import de.htw.wahlomat.model.Aussage;
import de.htw.wahlomat.repository.AdminRepository;
import de.htw.wahlomat.repository.AussageRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AussageService {

    private final AussageRepository aussageRepository;
    private final AdminRepository adminRepository;

    public AussageService(AussageRepository aussageRepository,
                          AdminRepository adminRepository) {
        this.aussageRepository = aussageRepository;
        this.adminRepository = adminRepository;
    }

    /**
     * Erstellt eine neue Aussage für einen bestimmten Admin.
     */
    public AussageAntwort erstelleAussage(UUID adminId, AussageErstellenAnfrage anfrage) {
        // Admin aus der Datenbank holen
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin existiert nicht: " + adminId));

        // neue Aussage bauen
        Aussage aussage = new Aussage(anfrage.inhalt(), admin);

        // in DB speichern
        aussageRepository.save(aussage);

        // Antwort-DTO zurückgeben
        return new AussageAntwort(
                aussage.getId(),
                aussage.getInhalt() /*,
                admin.getAdminID()*/
        );
    }

    /**
     * Liefert alle Aussagen aller Admins.
     */
    public List<AussageAntwort> holeAlleAussagen() {
        return aussageRepository.findAll().stream()
                .map(a -> new AussageAntwort(
                        a.getId(),
                        a.getInhalt()/* ,
                        a.getAdmin().getAdminID() */ // hier auch
                ))
                .toList();
    }

    /**
     * Löscht eine Aussage anhand ihrer ID.
     */
    public void loescheAussage(UUID aussageId) {
        aussageRepository.deleteById(aussageId);
    }
}
