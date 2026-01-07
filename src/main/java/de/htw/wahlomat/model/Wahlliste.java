package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.util.UUID;
@Entity
@Table(name = "wahlliste")
public class Wahlliste {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "gremium_id", nullable = false)
    private Gremium gremium;

    @ManyToOne
    @JoinColumn(name = "fachbereich_id", nullable = true)
    private Fachbereich fachbereich; // OPTIONAL

    // Getter / Setter
}
