package com.example.carrental.controller;

import com.example.carrental.model.Location;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locations")
public class LocationController {

    @PostMapping
    public ResponseEntity<Location> create() {
        return ResponseEntity.ok(
                new Location(1L, "Kyiv", "Center")
        );
    }

    @GetMapping
    public ResponseEntity<List<Location>> getAll() {
        return ResponseEntity.ok(List.of(
                new Location(1L, "Kyiv", "Center")
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Location> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                new Location(id, "Lviv", "Street 1")
        );
    }

    @GetMapping("/{id}/cars")
    public ResponseEntity<String> cars() {
        return ResponseEntity.ok("Cars in location");
    }
}