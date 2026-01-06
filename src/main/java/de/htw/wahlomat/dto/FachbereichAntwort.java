package de.htw.wahlomat.dto;

import java.util.UUID;
//wie der fachbereich als antwort ans frontend zurückgeschickt wird:
public record FachbereichAntwort(UUID id, String name) {}
