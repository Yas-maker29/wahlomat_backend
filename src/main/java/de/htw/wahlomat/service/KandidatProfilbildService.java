package de.htw.wahlomat.service;

import de.htw.wahlomat.model.Kandidat;
import de.htw.wahlomat.repository.KandidatenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

@Service
public class KandidatProfilbildService {

    private final KandidatenRepository kandidatenRepository;
    private final S3Client s3Client;
    private final S3Presigner s3Presigner;
    private final String bucketName;

    public KandidatProfilbildService(KandidatenRepository kandidatenRepository,
            S3Client s3Client,
            S3Presigner s3Presigner,
            @Value("${r2.bucket-name}") String bucketName) {
        this.kandidatenRepository = kandidatenRepository;
        this.s3Client = s3Client;
        this.s3Presigner = s3Presigner;
        this.bucketName = bucketName;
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
        String originalName = StringUtils.cleanPath(datei.getOriginalFilename());
        String extension = "";

        int dotIndex = originalName.lastIndexOf('.');
        if (dotIndex >= 0) {
            extension = originalName.substring(dotIndex);
        }

        // Neuer eindeutiger Object-Key (z.B. kandidaten/{id}/profil_{uuid}.jpg)
        String objectKey = "kandidaten/" + kandidatId + "/profil_" + UUID.randomUUID() + extension;

        // Datei nach R2 hochladen
        try (InputStream in = datei.getInputStream()) {
            PutObjectRequest putOb = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(objectKey)
                    .contentType(datei.getContentType())
                    .build();

            RequestBody requestBody = RequestBody.fromInputStream(in, datei.getSize());
            s3Client.putObject(putOb, requestBody);
        }

        // Altes Bild löschen (wenn vorhanden)
        String altesBildKey = kandidat.getProfilbildDateiname();
        if (altesBildKey != null && !altesBildKey.isBlank()) {
            loescheObject(altesBildKey);
        }

        kandidat.setProfilbildDateiname(objectKey);

        return objectKey;
    }

    // PROFILBILD URL GENERIEREN
    public Optional<String> generierePresignedUrl(UUID kandidatId) {
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden."));

        String objectKey = kandidat.getProfilbildDateiname();
        if (objectKey == null || objectKey.isBlank()) {
            return Optional.empty();
        }

        try {
            GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                    .bucket(bucketName)
                    .key(objectKey)
                    .build();

            GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
                    .signatureDuration(Duration.ofHours(1)) // URL 1 Stunde gültig
                    .getObjectRequest(getObjectRequest)
                    .build();

            PresignedGetObjectRequest presignedRequest = s3Presigner.presignGetObject(presignRequest);
            return Optional.of(presignedRequest.url().toString());

        } catch (S3Exception e) {
            // Log error?
            return Optional.empty();
        }
    }

    // PROFILBILD LÖSCHEN
    @Transactional
    public void loescheProfilbild(UUID kandidatId) {
        Kandidat kandidat = kandidatenRepository.findById(kandidatId)
                .orElseThrow(() -> new IllegalArgumentException("Kandidat nicht gefunden."));

        String objectKey = kandidat.getProfilbildDateiname();
        if (objectKey != null) {
            loescheObject(objectKey);
            kandidat.setProfilbildDateiname(null);
        }
    }

    private void loescheObject(String key) {
        try {
            DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();
            s3Client.deleteObject(deleteObjectRequest);
        } catch (S3Exception e) {
            // Ignorieren oder loggen, wenn Löschen fehlschlägt (Eventual Consistency)
        }
    }
}
