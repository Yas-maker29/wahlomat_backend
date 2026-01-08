package de.htw.wahlomat.dto;




import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class WahllisteRequest {

    @NotBlank
    private String listenname;

    @NotNull
    private UUID gremiumId;

    public String getListenname() { return listenname; }
    public UUID getGremiumId() { return gremiumId; }
}

