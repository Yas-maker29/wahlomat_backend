package de.htw.wahlomat.model;

import jakarta.persistence.*;

@Entity
@Table(name = "einmalpasswort", schema = "public")
public class EinmalPasswort {

    @Id
    @Column(name = "code", nullable = false, length = 255)
    private String code;

    @Column(name = "is_active", nullable = false)
    private boolean aktiv = true;

    protected EinmalPasswort() {}

    public EinmalPasswort(String code, boolean aktiv) {
        this.code = code;
        this.aktiv = aktiv;
    }

    // Getter
    public String getCode() { return code; }
    public boolean isAktiv() { return aktiv; }
}



