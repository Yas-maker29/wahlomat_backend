package de.htw.wahlomat.dto;

import java.util.List;
import java.util.UUID;

public class MatchingAntwort {
    private UUID waehlerId;
    private UUID fachbereichId; // aus DB (waehler.fachbereich)
    private String fachbereichName;
    private List<MatchingGremiumAntwort> ergebnisse;

    public MatchingAntwort(UUID waehlerId, UUID fachbereichId, String fachbereichName, List<MatchingGremiumAntwort> ergebnisse) {
        this.waehlerId = waehlerId;
        this.fachbereichId = fachbereichId;
        this.fachbereichName = fachbereichName;
        this.ergebnisse = ergebnisse;
    }

    public UUID getWaehlerId() { return waehlerId; }
    public UUID getFachbereichId() { return fachbereichId; }
    public String getFachbereichName() { return fachbereichName; }
    public List<MatchingGremiumAntwort> getErgebnisse() { return ergebnisse; }
}

