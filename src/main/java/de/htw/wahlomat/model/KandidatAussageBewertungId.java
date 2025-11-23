package de.htw.wahlomat.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

//Diese Klasse dient als request Objekt für die Bewertungsanfrage. Sie enthält die ID's
// des Kandidaten und der Aussage und der vergebenen Punktzahl. Über den Setter und getter
// können diese Werte dann erstellt und gelesen werden.
@Embeddable
public class KandidatAussageBewertungId implements Serializable {

    private UUID kandidatId;
    private UUID aussageId;

    // Standardkonstruktor
    public KandidatAussageBewertungId() {}

    // Konstruktor mit Feldern
    public KandidatAussageBewertungId(UUID kandidatId, UUID aussageId) {
        this.kandidatId = kandidatId;
        this.aussageId = aussageId;
    }

    // Getter
    public UUID getKandidatId() {
        return kandidatId;
    }

    public UUID getAussageId() {
        return aussageId;
    }

    // Setter
    public void setKandidatId(UUID kandidatId) {
        this.kandidatId = kandidatId;
    }

    public void setAussageId(UUID aussageId) {
        this.aussageId = aussageId;
    }

    // Wichtig für zusammengesetzte Schlüssel: equals und hashCode implementieren
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        KandidatAussageBewertungId that = (KandidatAussageBewertungId) o;
        return Objects.equals(kandidatId, that.kandidatId) &&
                Objects.equals(aussageId, that.aussageId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kandidatId, aussageId);
    }
}
