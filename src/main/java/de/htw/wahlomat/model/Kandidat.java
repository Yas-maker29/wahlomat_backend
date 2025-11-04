
package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "benutzer") // Tabellenname in der Datenbank
public class Kandidat {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id; // Eindeutige ID (UUID wird automatisch generiert)

    @Column(nullable = false)
    private String vorname;

    @Column(nullable = false)
    private String nachname;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwortHash; // Das verschlüsselte Passwort



    // Leerer Konstruktor – wird von JPA (also Hibernate) intern benötigt
    protected Kandidat() {}

    // Konstruktor zum Erstellen eines neuen Benutzers
    public Kandidat(String vorname, String nachname, String email, String passwortHash) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.email = email;
        this.passwortHash = passwortHash;
    }

    // Getter (Lesezugriffe) – werden von Spring/JPA gebraucht
    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getVorname() { return vorname; }
    public String getNachname() { return nachname; }

}
