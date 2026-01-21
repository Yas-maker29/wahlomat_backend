package de.htw.wahlomat.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
// Stellt sicher, dass jeder Kandidat pro Wahlliste nur einmal eingetragen werden kann
// Die Kombination aus kandidat_id und wahlliste_id ist in der Tabelle eindeutig
@Table(
        name = "wahlliste_kandidat",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"kandidat_id", "wahlliste_id"}
        )
)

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
