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

    @Column(name = "gremium_id")
    private UUID gremiumId;

    protected Wahlliste() {}
    public Wahlliste(String listenname, UUID gremiumId) {
        this.listenname = listenname;
        this.gremiumId = gremiumId;
    }
    // Getters and Setters...
    public UUID getId() { return id; }
    public String getListenname() { return listenname; }
    public void setListenname(String listenname) { this.listenname = listenname; }
    public UUID getGremiumId() { return gremiumId; }
    public void setGremiumId(UUID gremiumId) { this.gremiumId = gremiumId; }
}
