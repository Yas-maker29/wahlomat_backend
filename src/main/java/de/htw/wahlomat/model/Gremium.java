package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.util.UUID;

<<<<<<< src/main/java/de/htw/wahlomat/model/Gremium.java
// Dieses Model bildet die Tabelle "gremium" in der Datenbank ab.
// Es wird von JPA/Hibernate verwendet, um Daten zu speichern und abzurufen.
@Entity
// Name der Tabelle in der PostgreSQL-Datenbank
@Table(name = "gremium")
public class Gremium {

    // Eindeutige ID des Gremiums, wird automatisch generiert
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "gremium_id", updatable = false, nullable = false)
    private UUID gremiumId;

    // Name des Gremiums (z.B. "Fachbereichsrat"), darf nicht leer sein
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    // Referenz auf ein Fachbereich-Objekt (nicht nur ein String)
    // Die Beziehung wird ueber die Spalte "fachbereich_id" in der DB abgebildet
    // Fetch = LAZY bedeutet: Fachbereich wird erst geladen, wenn wirklich darauf zugegriffen wird
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fachbereich_id")
    private Fachbereich fachbereich;

    // Leerer Konstruktor wird von JPA/Hibernate benoetigt
    public Gremium() {}

    // Getter fuer die ID (wird fuer die API und DB-Zugriffe benoetigt)
    public UUID getGremiumId() {
        return gremiumId;
    }

    // Getter fuer den Namen
    public String getName() {
        return name;
    }

    // Getter fuer den verknuepften Fachbereich
    // Wird z.B. im Service benutzt, um den Fachbereichsnamen fuer das DTO zu holen
    public Fachbereich getFachbereich() {
        return fachbereich;
    }
}