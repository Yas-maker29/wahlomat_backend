package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "fachbereich")
public class Fachbereich {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    //uuid wird erzeugt
    private UUID id;

    @Column(nullable = false, unique = true, length = 255)
   //name unique damit nicht zb zwei mal fb 1 gibt
    private String name;

    protected Fachbereich() {}

    public Fachbereich(String name) {
        this.name = name;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
}


