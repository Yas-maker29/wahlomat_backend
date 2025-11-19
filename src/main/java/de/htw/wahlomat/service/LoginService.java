package de.htw.wahlomat.service;

import de.htw.wahlomat.dto.LoginAntwort;
import de.htw.wahlomat.model.Admin;
import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.repository.AdminRepository;
import de.htw.wahlomat.repository.KandidatenRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;

@Service
public class LoginService {

    private final KandidatenRepository kandidatenRepository;
    private final AdminRepository adminRepository;

    // kann das PASSWORT verschluesseln:
    private final BCryptPasswordEncoder passwortEncoder = new BCryptPasswordEncoder();

    public LoginService(KandidatenRepository kandidatenRepository,
                        AdminRepository adminBenutzerRepository) {
        this.kandidatenRepository = kandidatenRepository;
        this.adminRepository = adminBenutzerRepository;
    }

    public LoginAntwort login(String email, String passwort) {

        // email wirt genormt(alles kleinbuchstaben, lehrzeichen werden geloescht)
        String emailNorm = email.trim().toLowerCase(Locale.ROOT);

        // prueft ob eingabe mit einem Kandidaten as DB uebereinstimmt
        Optional<Kandidat> kandidatOpt = kandidatenRepository.findByEmail(emailNorm);
        if (kandidatOpt.isPresent()
                && kandidatOpt.get().checkPasswort(passwort, passwortEncoder)) {
            Kandidat kandidat = kandidatOpt.get();

            return new LoginAntwort(true, "KANDIDAT", "Login erfolgreich.", kandidat.getId().toString());

        }


        // prueft ob eingabe mit einem Admin as DB uebereinstimmt
        Optional<Admin> adminOpt = adminRepository.findByEmail(emailNorm);
        if (adminOpt.isPresent()
                && passwortEncoder.matches(passwort, adminOpt.get().getPasswortHash())) {
            Admin admin = adminOpt.get();
            return new LoginAntwort(true, "ADMIN", "Login erfolgreich.",admin.getId().toString());
        }

        // 3. Weder Kandidat noch Admin → Fehlermeldung
        return new LoginAntwort(false, null, "E-Mail oder Passwort fehlerhaft.",null);
    }
    //die LoginAtwort wird dann vom LoginController an die LoginAntwort uebergeben. das ist der Boddy
}
