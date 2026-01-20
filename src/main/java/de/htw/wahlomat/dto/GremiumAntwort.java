package de.htw.wahlomat.dto;

import java.util.UUID;

// Diese Klasse wird fuer die Antwort an das Frontend verwendet.
// Sie enthaelt nur die Daten, die wirklich gebraucht werden.
// Dadurch wird vermieden, dass beim JSON-Umwandeln Fehler verursacht werden.
public class GremiumAntwort {

    // Eindeutige ID des Gremiums
    private UUID gremiumId;
    // Name des Gremiums (z.B. "Fachbereichsrat")
    private String name;


    // Leerer Konstruktor
    public GremiumAntwort() {}

    // Konstruktor zum Erstellen eines Objekts mit allen Werten
    public GremiumAntwort(UUID gremiumId, String name) {
        this.gremiumId = gremiumId;
        this.name = name;

    }

    // Getter-Methoden, damit das Frontend auf die Daten zugreifen kann
    public UUID getGremiumId() { return gremiumId; }
    public String getName() { return name; }

}