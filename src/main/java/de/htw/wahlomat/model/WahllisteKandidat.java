package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "wahlliste_kandidat")
public class WahllisteKandidat {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "wahlliste_id", nullable = false)
    private UUID wahllisteId;

    @Column(name = "kandidat_id", nullable = false)
    private UUID kandidatId;

    protected WahllisteKandidat() {}
    public WahllisteKandidat(UUID wahllisteId, UUID kandidatId) {
        this.wahllisteId = wahllisteId;
        this.kandidatId = kandidatId;
    }
    public UUID getId() { return id; }
    public UUID getWahllisteId() { return wahllisteId; }
    public UUID getKandidatId() { return kandidatId; }
}
