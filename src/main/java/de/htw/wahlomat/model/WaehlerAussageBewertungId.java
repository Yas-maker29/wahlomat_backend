package de.htw.wahlomat.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

// Klasse (zusammengesetzter Schlüssel für Zwischentabelle waehler_aussage_bewertung von Waehler und Aussage)
@Embeddable
public class WaehlerAussageBewertungId implements Serializable {

    private UUID waehlerId;
    private UUID aussageId;

    // leerer Konstruktor für JPA
    public WaehlerAussageBewertungId() {
    }

    public WaehlerAussageBewertungId(UUID waehlerId, UUID aussageId) {
        this.waehlerId = waehlerId;
        this.aussageId = aussageId;
    }

    public UUID getWaehlerId() {
        return waehlerId;
    }

    public void setWaehlerId(UUID waehlerId) {
        this.waehlerId = waehlerId;
    }

    public UUID getAussageId() {
        return aussageId;
    }

    public void setAussageId(UUID aussageId) {
        this.aussageId = aussageId;
    }

    //equals und hashCode wichtig,damit JPA den Schlüssel richtig vergleichen kann
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WaehlerAussageBewertungId that)) return false;
        return Objects.equals(waehlerId, that.waehlerId)
                && Objects.equals(aussageId, that.aussageId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(waehlerId, aussageId);
    }
}

