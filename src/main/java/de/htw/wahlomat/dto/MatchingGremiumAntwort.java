package de.htw.wahlomat.dto;

import java.util.List;
import java.util.UUID;

public class MatchingGremiumAntwort {

    private UUID gremiumId;
    private String gremiumName;
    private UUID fachbereichId;
    private String fachbereichName;
    private List<MatchingKandidatAntwort> topKandidaten;

    public MatchingGremiumAntwort(
            UUID gremiumId,
            String gremiumName,
            UUID fachbereichId,
            String fachbereichName,
            List<MatchingKandidatAntwort> topKandidaten
    ) {
        this.gremiumId = gremiumId;
        this.gremiumName = gremiumName;
        this.fachbereichId = fachbereichId;
        this.fachbereichName = fachbereichName;
        this.topKandidaten = topKandidaten;
    }

    public UUID getGremiumId() { return gremiumId; }
    public String getGremiumName() { return gremiumName; }

    public UUID getFachbereichId() { return fachbereichId; }
    public String getFachbereichName() { return fachbereichName; }

    public List<MatchingKandidatAntwort> getTopKandidaten() { return topKandidaten; }

    // Convenience-Konstruktor
    public MatchingGremiumAntwort(
            UUID gremiumId,
            String gremiumName,
            List<MatchingKandidatAntwort> topKandidaten
    ) {
        this(gremiumId, gremiumName, null, null, topKandidaten);
    }
}
