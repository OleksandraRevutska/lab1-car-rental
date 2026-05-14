package com.example.carrental.controller;

import com.example.carrental.dto.RentalDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    @PostMapping
    public ResponseEntity<RentalDTO> create(@Valid @RequestBody RentalDTO dto) {
        dto.setId(1L);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<RentalDTO>> getAll() {
        RentalDTO rental = new RentalDTO();
        rental.setId(1L);
        rental.setStartDate(LocalDate.now());
        rental.setEndDate(LocalDate.now().plusDays(7));
        rental.setStatus("ACTIVE");
        rental.setCustomerId(1L);
        rental.setCarId(1L);
        rental.setLocationId(1L);

        return ResponseEntity.ok(List.of(rental));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RentalDTO> getById(@PathVariable Long id) {
        RentalDTO rental = new RentalDTO();
        rental.setId(id);
        rental.setStartDate(LocalDate.now());
        rental.setEndDate(LocalDate.now().plusDays(7));
        rental.setStatus("ACTIVE");
        rental.setCustomerId(1L);
        rental.setCarId(1L);
        rental.setLocationId(1L);

        return ResponseEntity.ok(rental);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RentalDTO> update(@PathVariable Long id,
                                            @Valid @RequestBody RentalDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok("Rental completed with id: " + id);
    }

    @GetMapping("/active")
    public ResponseEntity<String> getActiveRentals() {
        return ResponseEntity.ok("Active rentals");
    }
}