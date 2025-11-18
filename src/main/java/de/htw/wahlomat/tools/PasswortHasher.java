package de.htw.wahlomat.tools;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswortHasher {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String p1 = "WahlomatA!25";
        String p2 = "WahlomatB!25";
        String p3 = "WahlomatC!25";
        String p4 = "WahlomatD!25";

        System.out.println("Admin 1: " + encoder.encode(p1));
        System.out.println("Admin 2: " + encoder.encode(p2));
        System.out.println("Admin 3: " + encoder.encode(p3));
        System.out.println("Admin 4: " + encoder.encode(p4));
    }
}
//haben wir benutzt um die 4 oben festgelegegten passwoerter zu verschlusseln und in die DB zu legen