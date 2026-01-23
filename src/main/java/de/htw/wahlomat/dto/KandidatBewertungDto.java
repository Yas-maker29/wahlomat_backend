package de.htw.wahlomat.dto;

import java.util.UUID;

public class KandidatBewertungDto {
    private UUID aussageId;
    private int punkte;

    public KandidatBewertungDto() {}

    public KandidatBewertungDto(UUID aussageId, int punkte) {
        this.aussageId = aussageId;
        this.punkte = punkte;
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
