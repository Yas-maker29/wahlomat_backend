package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "gremium")
public class Gremium {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(name = "fachbereich_id")
    private UUID fachbereichId;

    protected Gremium() {}
    public Gremium(String name, UUID fachbereichId) {
        this.name = name;
        this.fachbereichId = fachbereichId;
    }
    // Getters and Setters...
    public UUID getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public UUID getFachbereichId() { return fachbereichId; }
    public void setFachbereichId(UUID fachbereichId) { this.fachbereichId = fachbereichId; }
}
