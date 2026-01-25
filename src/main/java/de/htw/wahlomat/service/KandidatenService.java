package de.htw.wahlomat.service;

import de.htw.wahlomat.repository.WahllisteKandidatRepository;
import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.repository.KandidatAussageBewertungRepository;
import de.htw.wahlomat.repository.KandidatenRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import java.util.UUID;
import de.htw.wahlomat.dto.KandidatListenDto;
import java.util.List;
import java.util.stream.Collectors;


//CHECK ; HASH ; SAVE
@Service
public class KandidatenService {

    private final KandidatenRepository kandidatenRepository;
    private final BCryptPasswordEncoder passwortEncoder = new BCryptPasswordEncoder();
    private final KandidatAussageBewertungRepository kandidatAussageBewertungRepository;
    private final WahllisteKandidatRepository wahllisteKandidatRepository;
    //BCryptPasswordEncoder ist eine klasse aus Spring. sie verschluesselt das passwort, bevor es in die DB kommt

    // Konstruktor:
    public KandidatenService(KandidatenRepository kandidatenRepository, KandidatAussageBewertungRepository kandidatAussageBewertungRepository, WahllisteKandidatRepository wahllisteKandidatRepository) {
        this.kandidatenRepository = kandidatenRepository; //ein Objekt vom Interface kandidatenRepository wird uebergebn
        this.kandidatAussageBewertungRepository = kandidatAussageBewertungRepository;
        this.wahllisteKandidatRepository = wahllisteKandidatRepository;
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

    public List<KandidatListenDto> holeAlleKandidatenAlphabetisch() {
        return kandidatenRepository.findAllByOrderByNachnameAscVornameAsc()
                .stream()
                .map(k -> new KandidatListenDto(
                        k.getId(),
                        k.getVorname(),
                        k.getNachname(),
                        k.getMatrikelnummer()
                ))
                .collect(Collectors.toList());
    }




    // setzt Freitext einmalig für einen Kandidaten über die ID
    @Transactional
    public Optional<Kandidat> setzeFreitextEinmalig(UUID kandidatId, String freitext) {
        return kandidatenRepository.findById(kandidatId)
                .map(kandidat -> {
                    if (kandidat.getFreitext() != null && !kandidat.getFreitext().isBlank()) {
                        throw new IllegalStateException("Freitext wurde bereits gesetzt.");
                    }
                    kandidat.setFreitext(freitext);
                    return kandidatenRepository.save(kandidat);
                });
    }

    // holt Freitext eines Kandidaten über die ID
    public Optional<String> holeFreitextNachId(UUID kandidatId) {
        return kandidatenRepository.findById(kandidatId)
                .map(Kandidat::getFreitext);
    }

    // setzt matrikelnummer für ein kandidaten und darf nur einmal eindeutig gesetzt werden

    @Transactional
    public void setzeMatrikelnummerEinmalig(UUID kandidatId, String matrikelnummer) {
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden."));
        if (matrikelnummer == null || matrikelnummer.isBlank()) {
            throw new IllegalArgumentException("Matrikelnummer darf nicht leer sein.");
        }
        // nur einmal setzen
        if (kandidat.getMatrikelnummer() != null && !kandidat.getMatrikelnummer().isBlank()) {
            throw new IllegalStateException("Matrikelnummer kann nur einmal gesetzt werden.");
        }   // unique check
        if (kandidatenRepository.findByMatrikelnummer(matrikelnummer).isPresent()) {
            throw new IllegalArgumentException("Matrikelnummer ist bereits vergeben.");
        }   kandidat.setMatrikelnummer(matrikelnummer);
        kandidatenRepository.save(kandidat);
    }
    // setzt oder überschreibt den Studiengang eines Kandidaten
    @Transactional
    public void setzeStudiengang(UUID kandidatId, String studiengang) {
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden."));
        if (studiengang == null || studiengang.isBlank()) {
            throw new IllegalArgumentException("Studiengang darf nicht leer sein.");
        }
        kandidat.setStudiengang(studiengang);
        kandidatenRepository.save(kandidat);
    }
    // verknüpft Kandidaten mit einem Fachbereich über die Fachbereich-ID
    // speichert die Fachbereich-ID beim Kandidaten
    // Fachbereich selbst liegt in einer eigenen Tabelle

    @Transactional
    public void setzeFachbereich(UUID kandidatId, UUID fachbereichId) {
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden."));
        if (fachbereichId == null) {
            throw new IllegalArgumentException("fachbereichId fehlt.");
        }   kandidat.setFachbereichId(fachbereichId);
        kandidatenRepository.save(kandidat);
    }

    // Fuehrt eine vollstaendige Loeschung eines Kandidaten durch:
    // Entfernt zuerst alle verknuepften Eintraege in abhaengigen Tabellen,
    // danach den Kandidaten selbst. Die Operation ist transaktional.
    @Transactional
    public void deleteKandidatKomplett(UUID kandidatId) {
        wahllisteKandidatRepository.deleteByKandidatId(kandidatId);        // Loescht Zuordnungen zu Wahllisten
        kandidatAussageBewertungRepository.deleteByKandidatId(kandidatId); // Loescht Bewertungen zu Aussagen
        kandidatenRepository.deleteById(kandidatId);                       // Loescht den Kandidaten endgueltig
    }

    // Gibt einen Kandidaten anhand seiner ID zurueck; wirft eine Exception, falls nicht gefunden
    public Kandidat findById(UUID id) {
        return kandidatenRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden"));
    }

    @Transactional
    public void loescheFreitext(UUID kandidatId) {
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden."));
        kandidat.setFreitext(null);
        kandidatenRepository.save(kandidat);
    }

}