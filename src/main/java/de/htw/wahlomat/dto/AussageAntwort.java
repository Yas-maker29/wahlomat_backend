package de.htw.wahlomat.dto;

import java.util.UUID;

// Antwort-Objekt für eine Aussage
public record AussageAntwort(UUID id, String inhalt /* , UUID adminId*/) {}

