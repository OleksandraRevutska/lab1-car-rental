package com.example.carrental.controller;

import com.example.carrental.dto.LocationDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locations")
public class LocationController {

    @PostMapping
    public ResponseEntity<LocationDTO> create(@Valid @RequestBody LocationDTO dto) {
        dto.setId(1L);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<LocationDTO>> getAll() {
        LocationDTO location = new LocationDTO();
        location.setId(1L);
        location.setCity("Kyiv");
        location.setAddress("Center");

        return ResponseEntity.ok(List.of(location));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationDTO> getById(@PathVariable Long id) {
        LocationDTO location = new LocationDTO();
        location.setId(id);
        location.setCity("Lviv");
        location.setAddress("Street 1");

        return ResponseEntity.ok(location);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LocationDTO> update(@PathVariable Long id,
                                              @Valid @RequestBody LocationDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok("Location deleted with id: " + id);
    }

    @GetMapping("/{id}/cars")
    public ResponseEntity<String> getCarsByLocation(@PathVariable Long id) {
        return ResponseEntity.ok("Cars in location with id: " + id);
    }
}