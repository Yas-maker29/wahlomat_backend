package de.htw.wahlomat.dto;

/**
 * Antwort für den Login-Endpunkt.
 * Wird als JSON an das Frontend geschickt.
 */
public class LoginAntwort {

    private boolean ok;       // true = Login erfolgreich
    private String rolle;     // "KANDIDAT", "ADMIN" oder null
    private String nachricht; // z.B. "Login erfolgreich." oder Fehlermeldung
    private String benutzerId;// ID des Kandidaten oder Admins (UUID als String)

    public LoginAntwort(boolean ok, String rolle, String nachricht, String benutzerId) {
        this.ok = ok;
        this.rolle = rolle;
        this.nachricht = nachricht;
        this.benutzerId = benutzerId;
    }

    public boolean isOk() {
        return ok;
    }

    public String getRolle() {
        return rolle;
    }

    public String getNachricht() {
        return nachricht;
    }
    public String getBenutzerId() {
        return benutzerId;
    }
}

