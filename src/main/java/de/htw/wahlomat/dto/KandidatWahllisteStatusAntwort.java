package de.htw.wahlomat.dto;

public class KandidatWahllisteStatusAntwort {
    private boolean hatWahlliste;

    public KandidatWahllisteStatusAntwort(boolean hatWahlliste) {
        this.hatWahlliste = hatWahlliste;
    }

    public boolean isHatWahlliste() {
        return hatWahlliste;
    }
}