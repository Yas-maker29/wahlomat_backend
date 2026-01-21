package de.htw.wahlomat.dto;

import java.util.UUID;

public class WahllisteKurzAntwort {
    private UUID id;
    private String listenname;

    public WahllisteKurzAntwort(UUID id, String listenname) {
        this.id = id;
        this.listenname = listenname;
    }

    public UUID getId() { return id; }
    public String getListenname() { return listenname; }
}

