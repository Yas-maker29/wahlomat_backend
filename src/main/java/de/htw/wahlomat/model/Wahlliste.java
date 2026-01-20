package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "wahlliste")
public class Wahlliste {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "listenname", nullable = false)
    private String listenname;

    // Beziehung zu Gremium
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gremium_id", nullable = false)
    private Gremium gremium;

    // NEU: Beziehung zu Fachbereich
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fachbereich_id", nullable = true)
    private Fachbereich fachbereich;

    protected Wahlliste() {}

    public Wahlliste(String listenname, Gremium gremium, Fachbereich fachbereich) {
        this.listenname = listenname;
        this.gremium = gremium;
        this.fachbereich = fachbereich;
    }

    public UUID getId() {
        return id;
    }

    public String getListenname() {
        return listenname;
    }

    public Gremium getGremium() {
        return gremium;
    }

    public Fachbereich getFachbereich() {
        return fachbereich;
    }
}
