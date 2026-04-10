package com.example.carrental.controller;

import com.example.carrental.model.Car;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    @PostMapping
    public ResponseEntity<Car> create() {
        return ResponseEntity.ok(
                new Car(1L, "BMW", "X5", 2020, "AA1234BB")
        );
    }

    @GetMapping
    public ResponseEntity<List<Car>> getAll() {
        return ResponseEntity.ok(List.of(
                new Car(1L, "BMW", "X5", 2020, "AA1234BB")
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Car> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                new Car(id, "Audi", "A6", 2019, "BB5678CC")
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Car> update(@PathVariable Long id) {
        return ResponseEntity.ok(
                new Car(id, "UpdatedBrand", "UpdatedModel", 2023, "UPD123")
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok("Deleted car " + id);
    }

    @GetMapping("/location/{locationId}")
    public ResponseEntity<Car> getByLocation(@PathVariable Long locationId) {
        return ResponseEntity.ok(
                new Car(1L, "Toyota", "Camry", 2021, "CC1111DD")
        );
    }
}
