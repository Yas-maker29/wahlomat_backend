package de.htw.wahlomat.dto;

import java.util.UUID;

// Diese Klasse enthält die Daten, die das Frontend schickt,wenn ein Wähler eine einzelne Aussage bewertet.

public class WaehlerAussageBewertungRequest {

    private UUID waehlerId;  // ID vom Wähler (anonym aber eindeutig)
    private UUID aussageId;  // ID von Aussage,die bewertet wird
    private int punkte;      // Punktebewertung,

    // Leerer Konstruktor, den Spring für das Mapping von JSON -> Java braucht
    public WaehlerAussageBewertungRequest() {
    }

    // Konstruktor mit allen Feldern
    public WaehlerAussageBewertungRequest(UUID waehlerId, UUID aussageId, int punkte) {
        this.waehlerId = waehlerId;
        this.aussageId = aussageId;
        this.punkte = punkte;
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

    public int getPunkte() {
        return punkte;
    }

    public void setPunkte(int punkte) {
        this.punkte = punkte;
    }
}

