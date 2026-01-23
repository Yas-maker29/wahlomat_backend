package de.htw.wahlomat.model;

import jakarta.persistence.*;//fuer die JPA-Annotationen

import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity //die Klasse ist ein DB-Objekt
@Table(name = "admin")
public class Admin {

    @Id
    @Column(name = "admin_id")
    private UUID adminID;

    @Column(nullable = false, unique = true, length = 255)//email:darf nicht leer sein/darf nur einmal vorkommen/maximale laenge 255
    private String email;

    @Column(nullable = false, length = 100)
    private String passwortHash;

    protected Admin() {//Konstruktor fuer JPA/Hibernate
    }

    public Admin(String email, String passwortHash) {//normaler Konstruktor
        this.email = email;
        this.passwortHash = passwortHash;
    }

    public UUID getAdminID() {
        return adminID;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswortHash() {
        return passwortHash;
    }
    public java.util.UUID getId() {
        return adminID;
    }
}
