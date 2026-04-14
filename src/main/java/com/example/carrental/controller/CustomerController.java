package com.example.carrental.controller;

import com.example.carrental.model.Customer;
import com.example.carrental.model.Rental;
import com.example.carrental.service.CustomerService;
import com.example.carrental.service.RentalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final RentalService rentalService;

    public CustomerController(CustomerService customerService, RentalService rentalService) {
        this.customerService = customerService;
        this.rentalService = rentalService;
    }

    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        return ResponseEntity.ok(customerService.save(customer));
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAll() {
        return ResponseEntity.ok(customerService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getById(id));
    }

    @GetMapping("/{id}/rentals")
    public ResponseEntity<List<Rental>> getCustomerRentals(@PathVariable Long id) {
        return ResponseEntity.ok(rentalService.getByCustomerId(id));
    }
}