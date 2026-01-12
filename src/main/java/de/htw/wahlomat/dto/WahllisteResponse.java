package de.htw.wahlomat.dto;

import java.util.UUID;

public class WahllisteResponse {

    private UUID id;
    private String listenname;
    private String gremiumName;        // NEU
    private String fachbereichName;    // NEU (optional)

    public WahllisteResponse(
            UUID id,
            String listenname,
            String gremiumName,
            String fachbereichName
    ) {
        this.id = id;
        this.listenname = listenname;
        this.gremiumName = gremiumName;
        this.fachbereichName = fachbereichName;
    }

    public UUID getId() {
        return id;
    }

    public String getListenname() {
        return listenname;
    }

    public String getGremiumName() {
        return gremiumName;
    }

    public String getFachbereichName() {
        return fachbereichName;
    }
}
