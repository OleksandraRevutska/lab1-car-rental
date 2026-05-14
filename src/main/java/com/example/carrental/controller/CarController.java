package com.example.carrental.controller;

import com.example.carrental.dto.CarDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    @PostMapping
    public ResponseEntity<CarDTO> create(@Valid @RequestBody CarDTO dto) {
        dto.setId(1L);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<CarDTO>> getAll() {
        CarDTO car = new CarDTO();
        car.setId(1L);
        car.setBrand("Toyota");
        car.setModel("Camry");
        car.setYear(2020);
        car.setLicensePlate("AA1234BB");
        car.setLocationId(1L);

        return ResponseEntity.ok(List.of(car));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarDTO> getById(@PathVariable Long id) {
        CarDTO car = new CarDTO();
        car.setId(id);
        car.setBrand("Toyota");
        car.setModel("Camry");
        car.setYear(2020);
        car.setLicensePlate("AA1234BB");
        car.setLocationId(1L);

        return ResponseEntity.ok(car);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarDTO> update(@PathVariable Long id,
                                         @Valid @RequestBody CarDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok("Car deleted with id: " + id);
    }

    @GetMapping("/location/{locationId}")
    public ResponseEntity<String> getCarsByLocation(@PathVariable Long locationId) {
        return ResponseEntity.ok("Cars by location with id: " + locationId);
    }
}