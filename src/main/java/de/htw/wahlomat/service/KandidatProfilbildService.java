package de.htw.wahlomat.service;

import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.repository.KandidatenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.Optional;
import java.util.UUID;

@Service
public class KandidatProfilbildService {

    private final KandidatenRepository kandidatenRepository;
    private final Path uploadRoot;//der Pfad wo Profilbilder gespeichert werden

    public KandidatProfilbildService(KandidatenRepository kandidatenRepository,
                                     @Value("${app.profilbilder.ordner:uploads/profilbilder}") String uploadDir)
        //@Value("${app.profilbilder.ordner:uploads/profilbilder}") String uploadDir) Pfad zum Speicherort der Profilbilder
            throws IOException {
        this.kandidatenRepository = kandidatenRepository;
        this.uploadRoot = Paths.get(uploadDir).toAbsolutePath().normalize();//formt den ornerpfad zum absoluten pfad(vollstaendigem Pfad)
        Files.createDirectories(this.uploadRoot); // Ordner anlegen, falls nicht vorhanden
    }

    // PROFILBILD SPEICHERN :
    @Transactional
    public String speichereProfilbild(UUID kandidatId, MultipartFile datei) throws IOException {
        if (datei == null || datei.isEmpty()) {
            throw new IllegalArgumentException("Es wurde keine Datei hochgeladen.");
        }

        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden."));

        // Dateiname bereinigen
        String originalName = StringUtils.cleanPath(datei.getOriginalFilename());//bearbeitet den orginal dateinamen,falls unsichere Zeichen enthallten sind
        String extension = "";//hier wird der dateityp spaeter gespeichert

        int dotIndex = originalName.lastIndexOf('.');//sucht im dateinamen den letzten . z.b. "meinBild.png" → Punkt ist bei Index 8
        if (dotIndex >= 0) {
            extension = originalName.substring(dotIndex); //nach den . steht der dateityp, dieser kann nun gespeichert werden
        }

        // Neuer eindeutiger Dateiname
        String neuerDateiname = kandidatId + "_" + UUID.randomUUID() + extension;
        Path ziel = uploadRoot.resolve(neuerDateiname);
        //ein system macht neuen dateinamen und fuegt sie in der pfad ein

        // Datei speichern
        try (InputStream in = datei.getInputStream()) {//datei als stream(datenstrom)
            Files.copy(in, ziel, StandardCopyOption.REPLACE_EXISTING);//dateistrom wird in ziel gespeichert,(StandardCopyOption.REPLACE_EXISTING falls dateiname schon existiert wird ueberschrieben)
        }

        // Altes Bild löschen (wenn man neues hochlaed)
        String altesBild = kandidat.getProfilbildDateiname();
        if (altesBild != null) {//ist ein bild da?
            Files.deleteIfExists(uploadRoot.resolve(altesBild));//holt den pfad des bildes und loescht
        }

        kandidat.setProfilbildDateiname(neuerDateiname);//das ist der return von der neuen datei

        return neuerDateiname;
    }

    // PROFILBILD LADEN:
    public Optional<Resource> ladeProfilbild(UUID kandidatId) throws IOException {
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden."));

        String dateiname = kandidat.getProfilbildDateiname();
        if (dateiname == null) {
            return Optional.empty();
        }

        Path pfad = uploadRoot.resolve(dateiname);
        Resource resource = new UrlResource(pfad.toUri());//wandelt pfad in URL um

        if (!resource.exists() || !resource.isReadable()) {
            return Optional.empty();//falls keine datei da ist
        }

        return Optional.of(resource);//die gefundende datei
    }

    // PROFILBILD LÖSCHEN
    @Transactional
    public void loescheProfilbild(UUID kandidatId) throws IOException {
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden."));

        String dateiname = kandidat.getProfilbildDateiname();
        if (dateiname != null) {
            Files.deleteIfExists(uploadRoot.resolve(dateiname));//loesche datei,falls existiert
            kandidat.setProfilbildDateiname(null);
        }
    }
}
