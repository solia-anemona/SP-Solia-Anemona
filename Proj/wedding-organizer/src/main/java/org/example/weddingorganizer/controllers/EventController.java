package org.example.weddingorganizer.controllers;

import org.example.weddingorganizer.model.*;
import org.example.weddingorganizer.persistence.EventZoneRepository;
import org.example.weddingorganizer.visitor.EventSummaryVisitor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventController {

    private final EventZoneRepository repository;

    public EventController(EventZoneRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<EventZone> getAllZones() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventZone> getZoneById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public EventZone createRootEvent(@RequestBody EventZone event) {
        return repository.save(event);
    }

    @PostMapping("/{parentId}/add")
    public ResponseEntity<EventZone> addChildToZone(@PathVariable Long parentId, @RequestBody EventComponent component) {
        return repository.findById(parentId).map(parent -> {
            parent.add(component);
            return ResponseEntity.ok(repository.save(parent));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<EventSummaryVisitor> getZoneSummary(@PathVariable Long id) {
        return repository.findById(id).map(zone -> {
            EventSummaryVisitor visitor = new EventSummaryVisitor();
            zone.accept(visitor);
            return ResponseEntity.ok(visitor);
        }).orElse(ResponseEntity.notFound().build());
    }
}