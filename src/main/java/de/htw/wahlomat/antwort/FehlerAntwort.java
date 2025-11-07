package de.htw.wahlomat.antwort;

/**
 * hier wird das Format fuer die antwort fuer das frontend definiert
 */
public class FehlerAntwort {

    private boolean ok;
    private String nachricht;

    public FehlerAntwort(boolean ok, String nachricht) {
        this.ok = ok;
        this.nachricht = nachricht;
    }

    public boolean isOk() {
        return ok;
    }

    public String getNachricht() {
        return nachricht;
    }
}

