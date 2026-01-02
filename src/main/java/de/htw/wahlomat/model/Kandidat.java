
package de.htw.wahlomat.model;

import jakarta.persistence.*;//Schnittstelle zwischen Java und Datenbank. ohne das wuerde Java nicht wissen was z.B. @Entiti bedeutet

import java.util.UUID;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;



@Entity //legt eine Tabelle an
@Table(name = "kandidat") // Tabellenname in der DB
public class Kandidat {

    @Id //legt den Primaerschluessel in DB fest
    @GeneratedValue(strategy = GenerationType.UUID)// Spring weiß das ID generiert werden soll bevor Kanidaten-Objekt gespeichert wird
    private UUID id;

    @Column(nullable = false)//@Column erzeugt Spalte in Tabelle. (nullable = false) die Spalte muss bei Objekt erzeugung ausgefuellt werden
    private String vorname;

    @Column(nullable = false)
    private String nachname;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwort;

    @Column(name = "freitext", columnDefinition = "TEXT")//neue Spalte Freitext
    private String freitext;




    // Übersetzung eintraege in SQL fuer die DB
    protected Kandidat() {}

    // unser Kandidaten-Konstruktor
    public Kandidat(String vorname, String nachname, String email, String passwort) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.email = email;
        this.passwort = passwort;
    }


    public UUID getId() { return id; }
    public String getEmail() { return email; }
    public String getVorname() { return vorname; }
    public String getNachname() { return nachname; }
    public String getFreitext() { return freitext; }

    // wird nur im Service genutzt, um Freitext einmalig zu setzen
    public void setFreitext(String freitext) { this.freitext = freitext; }


    public boolean checkPasswort(String eingabe, BCryptPasswordEncoder encoder) {
        return encoder.matches(eingabe, this.passwort);
    }
    //Profilbild:
    @Column(name = "profilbild_dateiname")
    private String profilbildDateiname;


    public String getProfilbildDateiname() {
        return profilbildDateiname;
    }

    public void setProfilbildDateiname(String profilbildDateiname) {
        this.profilbildDateiname = profilbildDateiname;
    }

    @Column(name = "matrikelnummer", unique = true, length = 20)
    //das ist die eindeutige martikelnummer eines kandidaten, darf nur einmal gesetzt und nicht doppelt vorkommen
    private String matrikelnummer;

    @Column(name = "studiengang", length = 255)
    //studeingang eingabe als klartext
    private String studiengang;

    // speichert nur die UUID vom Fachbereich (FK in DB)
    @Column(name = "fachbereich_id")
    //speichert uuid des fachbereich, ist ein fremdschlüssel auf die tabelle fachbereich
    private UUID fachbereichId;
    public String getMatrikelnummer() { return matrikelnummer; }
    public void setMatrikelnummer(String matrikelnummer) { this.matrikelnummer = matrikelnummer; }

    public String getStudiengang() { return studiengang; }
    public void setStudiengang(String studiengang) { this.studiengang = studiengang; }

    public UUID getFachbereichId() { return fachbereichId; }
    public void setFachbereichId(UUID fachbereichId) { this.fachbereichId = fachbereichId; }


}