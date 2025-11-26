package de.htw.wahlomat.model;

import jakarta.persistence.*;

// diese Entity gehört zur Tabelle waehler_aussage_bewertung in der DB,es wird gespeichert, welcher Wähler welche Aussage mit wie vielen Punkten bewertet hat
@Entity
@Table(name = "waehler_aussage_bewertung")
public class WaehlerAussageBewertung {

    @EmbeddedId
    private WaehlerAussageBewertungId id;  //zusammengesetzter Schlüssel (Wähler + Aussage)

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("waehlerId") // verbindet das Feld waehlerId aus der ID-Klasse mit diesem Waehler-Eintrag
    @JoinColumn(name = "waehler_id", nullable = false)
    private Waehler waehler; //Wähler,der bewertet

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("aussageId") //verbindet Feld aussageId aus ID-Klasse mit dieser Aussage
    @JoinColumn(name = "aussage_id", nullable = false)
    private Aussage aussage; // Aussage die bewertet wird

    @Column(nullable = false)
    private int punkte; // die eigentliche Bewertung

    // Leerer Konstruktor für JPA
    protected WaehlerAussageBewertung() {
    }

    // Konstruktor zum einfachen Erstellen einer neuen Bewertung im Code
    public WaehlerAussageBewertung(Waehler waehler, Aussage aussage, int punkte) {
        this.waehler = waehler;
        this.aussage = aussage;
        this.punkte = punkte;
        // hier setzen wir die zusammengesetzte ID von Wähler+Aussage
        this.id = new WaehlerAussageBewertungId(waehler.getId(), aussage.getId());
    }

    public WaehlerAussageBewertungId getId() {
        return id;
    }

    public Waehler getWaehler() {
        return waehler;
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

