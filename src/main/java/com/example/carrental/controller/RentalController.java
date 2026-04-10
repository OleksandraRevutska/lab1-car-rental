package com.example.carrental.controller;

import com.example.carrental.model.Rental;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    @PostMapping
    public ResponseEntity<Rental> create() {
        return ResponseEntity.ok(
                new Rental(1L, LocalDate.now(), LocalDate.now().plusDays(5), "ACTIVE")
        );
    }

    @GetMapping
    public ResponseEntity<List<Rental>> getAll() {
        return ResponseEntity.ok(List.of(
                new Rental(1L, LocalDate.now(), LocalDate.now().plusDays(5), "ACTIVE")
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rental> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                new Rental(id, LocalDate.now(), LocalDate.now().plusDays(3), "DONE")
        );
    }

    @GetMapping("/active")
    public ResponseEntity<String> active() {
        return ResponseEntity.ok("Active rentals OK");
    }
}