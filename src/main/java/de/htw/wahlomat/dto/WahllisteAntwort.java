package de.htw.wahlomat.dto;

import java.util.UUID;

// DTO (Data Transfer Object) fuer die Darstellung einer Wahlliste in der API
// Enthaelt nur die fuer den Client relevanten Informationen
public class WahllisteAntwort {

    private UUID id;
    private String listenname;
    private UUID gremiumId;
    private String gremiumName;

    // Konstruktor zum Erstellen eines Wahllisten-DTOs mit allen notwendigen Daten
    public WahllisteAntwort(UUID id, String listenname, UUID gremiumId, String gremiumName) {
        this.id = id;
        this.listenname = listenname;
        this.gremiumId = gremiumId;
        this.gremiumName = gremiumName;
    }

    // Getter
    public UUID getId() { return id; }
    public String getListenname() { return listenname; }
    public UUID getGremiumId() { return gremiumId; }
    public String getGremiumName() { return gremiumName; }
}