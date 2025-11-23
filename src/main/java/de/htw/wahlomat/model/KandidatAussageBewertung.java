package de.htw.wahlomat.model;

import jakarta.persistence.*;

@Entity
@Table(name = "kandidat_aussage_bewertung") // Name der Zwischentabelle
public class KandidatAussageBewertung {

    @EmbeddedId
    private KandidatAussageBewertungId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("kandidatId") // Mappt die kandidatId aus dem EmbeddedId
    @JoinColumn(name = "kandidat_id", nullable = false)
    private Kandidat kandidat;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("aussageId") // Mappt die aussageId aus dem EmbeddedId
    @JoinColumn(name = "aussage_id", nullable = false)
    private Aussage aussage;

    @Column(nullable = false)
    private int punkte; // Die Bewertung von 1-10

    // Standardkonstruktor
    protected KandidatAussageBewertung() {}

    // Konstruktor für die Erstellung einer neuen Bewertung
    public KandidatAussageBewertung(Kandidat kandidat, Aussage aussage, int punkte) {
        this.kandidat = kandidat;
        this.aussage = aussage;
        this.punkte = punkte;
        this.id = new KandidatAussageBewertungId(kandidat.getId(), aussage.getId());
    }

    // Getter und Setter
    public KandidatAussageBewertungId getId() {
        return id;
    }

    public Kandidat getKandidat() {
        return kandidat;
    }

    public Aussage getAussage() {
        return aussage;
    }

    public int getPunkte() {
        return punkte;
    }

    public void setPunkte(int punkte) {
        this.punkte = punkte;
    }
}
