package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "waehler")   // Diese Klasse gehört zur Tabelle waehler in unserer DB
public class Waehler {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)   // ID automatisch von Hibernate als UUID erzeugt
    @Column(name = "id", nullable = false, updatable = false, columnDefinition = "uuid")
    private UUID id;
//fachbereich als filter für matches dann
    //al fk gespeichert
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fachbereich_id")
    private Fachbereich fachbereich;

    // leerer Konstruktor,den JPA/Spring braucht. Den benutzen wir nicht selbst.
    public Waehler() {}


    public UUID getId() {
        return id;   // einfach nur ID vom Wähler
    }
    public Fachbereich getFachbereich() { return fachbereich; }
    public void setFachbereich(Fachbereich fachbereich) { this.fachbereich = fachbereich; }

}
