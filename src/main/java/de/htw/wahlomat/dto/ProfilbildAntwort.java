package de.htw.wahlomat.dto;

public class ProfilbildAntwort {

    private boolean ok;
    private String nachricht;
    private String dateiname;

    public ProfilbildAntwort(boolean ok, String nachricht, String dateiname) {
        this.ok = ok;
        this.nachricht = nachricht;
        this.dateiname = dateiname;//damit frontend den namen der datei hat
    }

    public boolean isOk() {
        return ok;
    }

    public String getNachricht() {
        return nachricht;
    }

    public String getDateiname() {
        return dateiname;
    }
}
