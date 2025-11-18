package de.htw.wahlomat.service;

import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.repository.KandidatenRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;


@Service
public class KandidatenService {

    private final KandidatenRepository kandidatenRepository;
    private final BCryptPasswordEncoder passwortEncoder = new BCryptPasswordEncoder();
    //BCryptPasswordEncoder ist eine klasse aus Spring. sie verschluesselt das passwort, bevor es in die DB kommt

    // Konstruktor:
    public KandidatenService(KandidatenRepository kandidatenRepository) {
        this.kandidatenRepository = kandidatenRepository; //ein Objekt vom Interface kandidatenRepository wird uebergebn
    }

    @Transactional
    /*das stellt sicher, dass wenn im folgenen code alles ok ist alle daten in der DB gespeichert werden
    falls ein fehler auftritt wird nichts gespeicher!
     */
    public Kandidat registriere(String vorname, String nachname, String email, String passwort) {//Methode wird in KandidatenController aufgerufen
        // Prüfen, ob E-Mail bereits existiert
        if (kandidatenRepository.findByEmail(email).isPresent()) {//ruft die methode auf um zu pruefen, ob diese Email bereits in DB existiert
            throw new IllegalArgumentException("E-Mail-Adresse ist bereits registriert!");
        }

        // Passwort verschlüsseln:
        String passwortHash = passwortEncoder.encode(passwort);

        // Kandidaten-Objekt wird  erstellt und in DB gespeichert:
        Kandidat kandidat = new Kandidat(vorname, nachname, email, passwortHash);
        return kandidatenRepository.save(kandidat);
    }

    public boolean login(String email, String passwort) {
        return kandidatenRepository.findByEmail(email)
                .map(kandidat -> kandidat.checkPasswort(passwort, passwortEncoder))
                .orElse(false);
    }



// Setzt den Freitext einmalig für einen Kandidaten (POST).
// per E-Mail prüfen, ob schon ein Text vorhanden ist.
@Transactional
public Optional<Kandidat> setzeFreitextEinmalig(String email, String freitext) {
    return kandidatenRepository.findByEmail(email)// Kandidat über E-Mail suchen
            .map(kandidat -> {
                // prüfen ob schon ein gültiger Freitext existiert
                if (kandidat.getFreitext() != null && !kandidat.getFreitext().isBlank()) {
                    throw new IllegalStateException("Freitext wurde bereits gesetzt.");
                }

                kandidat.setFreitext(freitext); // Freitext zum ersten Mal setzen
                return kandidatenRepository.save(kandidat);//speichern
            });

}
// Holt den Freitext eines Kandidaten über die E-Mail.
// Optional, falls es den Kandidaten oder den Text nicht gibt.
    public Optional<String> holeFreitextNachEmail(String email) {
    return kandidatenRepository.findByEmail(email)
            .map(Kandidat::getFreitext);
}

}





