package de.htw.wahlomat.dto;

import java.util.List;
import java.util.UUID;

public class MatchingKandidatAntwort {
    private UUID kandidatId;
    private String name;
    private double prozent;
    private List<WahllisteKurzAntwort> wahllisten;
    private String profilbildUrl;

    public MatchingKandidatAntwort(UUID kandidatId, String name, double prozent, List<WahllisteKurzAntwort> wahllisten,
            String profilbildUrl) {
        this.kandidatId = kandidatId;
        this.name = name;
        this.prozent = prozent;
        this.wahllisten = wahllisten;
        this.profilbildUrl = profilbildUrl;
    }

    public UUID getKandidatId() {
        return kandidatId;
    }

    public String getName() {
        return name;
    }

    public double getProzent() {
        return prozent;
    }

    public List<WahllisteKurzAntwort> getWahllisten() {
        return wahllisten;
    }

    public String getProfilbildUrl() {
        return profilbildUrl;
    }
}
