package de.htw.wahlomat.model;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "gremium")
public class Gremium {

    // Eindeutige ID des Gremiums
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "gremium_id", updatable = false, nullable = false)
    private UUID gremiumId;

    // Name des Gremiums (z.B. "Fachbereichsrat")
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    // Leerer Konstruktor (Pflicht für JPA)
    public Gremium() {}

    // Getter für ID
    public UUID getGremiumId() {
        return gremiumId;
    }

    // Getter für Name
    public String getName() {
        return name;
    }

    // (optional) Setter
    public void setName(String name) {
        this.name = name;
    }
}
