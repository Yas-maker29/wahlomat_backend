package de.htw.wahlomat.dto;

import java.util.UUID;

// DTO zur Darstellung der oeffentlichen Profildaten eines Kandidaten
public record KandidatenProfilDto(
        String name,
        String text,
        String matrikelnummer,
        String studiengang,
        String fachbereichName
) {}
