package de.htw.wahlomat.dto;

import java.util.UUID;

public class KandidatAussageBewertungRequest {

    private UUID kandidatId;
    private UUID aussageId;
    private int punkte; // Bewertung von 1-10

    // Standardkonstruktor
    public KandidatAussageBewertungRequest() {}


    // Konstruktor mit Feldern
    public KandidatAussageBewertungRequest(UUID kandidatId, UUID aussageId, int punkte) {
        this.kandidatId = kandidatId;
        this.aussageId = aussageId;
        this.punkte = punkte;
    }

    // Getter und Setter
    public UUID getKandidatId() {
        return kandidatId;
    }

    public void setKandidatId(UUID kandidatId) {
        this.kandidatId = kandidatId;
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
