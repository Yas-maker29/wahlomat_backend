package de.htw.wahlomat.controller;

import de.htw.wahlomat.dto.WahllisteRequest;
import de.htw.wahlomat.dto.WahllisteResponse;
import de.htw.wahlomat.service.WahllistenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/wahllisten")
public class WahllistenController {

    private final WahllistenService service;

    public WahllistenController(WahllistenService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UUID> create(@RequestBody @Valid WahllisteRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<WahllisteResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
