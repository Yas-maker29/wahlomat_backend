package de.htw.wahlomat.service;

import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.repository.KandidatenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final KandidatenRepository kandidatenRepository;
    private final BCryptPasswordEncoder passwortEncoder = new BCryptPasswordEncoder();

    @Autowired
    public LoginService(KandidatenRepository kandidatenRepository) {
        this.kandidatenRepository = kandidatenRepository;
    }

    public boolean login(String email, String passwort) {
        return kandidatenRepository.findByEmail(email)
                .map(kandidat -> kandidat.checkPasswort(passwort, passwortEncoder))
                .orElse(false);
    }
}