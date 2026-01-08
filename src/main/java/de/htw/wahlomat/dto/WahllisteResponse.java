package de.htw.wahlomat.dto;


import java.util.UUID;

public class WahllisteResponse {

    private UUID id;
    private String listenname;

    public WahllisteResponse(UUID id, String listenname) {
        this.id = id;
        this.listenname = listenname;
    }

    public UUID getId() { return id; }
    public String getListenname() { return listenname; }
}
