package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.MatchingAntwort;
import de.htw.wahlomat.service.MatchingService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/matching")
public class MatchingController {

    private final MatchingService matchingService;

    public MatchingController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    @GetMapping("/{waehlerId}")
    public MatchingAntwort getMatching(@PathVariable UUID waehlerId) {
        return matchingService.berechneMatching(waehlerId);
    }
}

