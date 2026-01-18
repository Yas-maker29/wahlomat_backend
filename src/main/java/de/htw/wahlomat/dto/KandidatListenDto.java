package de.htw.wahlomat.dto;

import java.util.UUID;

public record KandidatListenDto(
        UUID kandidatenId,
        String vorname,
        String nachname
) {}
/*diese daten schickt BE ans FE, wenn danach gefragt wird welche
kandidaten auf wahlliste stehen*/
