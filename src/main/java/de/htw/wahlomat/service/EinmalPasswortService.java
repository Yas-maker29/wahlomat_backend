package de.htw.wahlomat.service;

import de.htw.wahlomat.repository.EinmalPasswortRepository;
import org.springframework.stereotype.Service;

@Service
public class EinmalPasswortService {
    private final EinmalPasswortRepository repository;
    public EinmalPasswortService(EinmalPasswortRepository repo) { this.repository = repo; }

    public boolean pruefe(String code) {
        return repository.existsByCodeAndAktivTrue(code);

    }
}
