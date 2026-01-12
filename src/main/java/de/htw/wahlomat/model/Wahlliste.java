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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gremium_id", nullable = false)
    private Gremium gremium;

    protected Wahlliste() {}

    public Wahlliste(String listenname, Gremium gremium) {
        this.listenname = listenname;
        this.gremium = gremium;
    }

    public UUID getId() { return id; }
    public String getListenname() { return listenname; }
    public Gremium getGremium() { return gremium; }
}
