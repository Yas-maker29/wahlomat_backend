package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "aussagen")
public class Aussage {

    @Id
    @GeneratedValue
    private UUID id; // Primärschlüssel der Aussage

    @Column(nullable = false, columnDefinition = "text")
    private String inhalt;

    // (1) Beziehung zur 1:nc Admin-Tabelle
    // Viele Aussagen oder eine Aussage erstehlt genau von einem Admin = @ManyToOne
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id", nullable = false)
    private Admin admin;

    // Leerer Konstruktor für JPA
    protected Aussage() {}

    //  Konstruktor für die Erstellung einer Aussage
    public Aussage(String inhalt, Admin admin) {
        this.inhalt = inhalt;
        this.admin = admin;
    }

    // Getter
    public UUID getId() {
        return id;
    }

    public String getInhalt() {
        return inhalt;
    }

    public Admin getAdmin() {
        return admin;
    }
}
