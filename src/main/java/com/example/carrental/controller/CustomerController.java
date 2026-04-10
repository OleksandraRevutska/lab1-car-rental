package com.example.carrental.controller;

import com.example.carrental.model.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @PostMapping
    public ResponseEntity<Customer> create() {
        return ResponseEntity.ok(
                new Customer(1L, "Ivan", "Ivanov", "ivan@mail.com", "123")
        );
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAll() {
        return ResponseEntity.ok(List.of(
                new Customer(1L, "Ivan", "Ivanov", "ivan@mail.com", "123")
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                new Customer(id, "Test", "User", "test@mail.com", "000")
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id) {
        return ResponseEntity.ok(
                new Customer(id, "Updated", "User", "upd@mail.com", "999")
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok("Deleted customer " + id);
    }

    @GetMapping("/{id}/rentals")
    public ResponseEntity<String> rentals(@PathVariable Long id) {
        return ResponseEntity.ok("Rentals for customer " + id);
    }
}