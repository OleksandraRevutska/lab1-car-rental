package com.example.carrental.controller;

import com.example.carrental.dto.CustomerDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @PostMapping
    public ResponseEntity<CustomerDTO> create(@Valid @RequestBody CustomerDTO dto) {
        dto.setId(1L);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<CustomerDTO>> getAll() {
        CustomerDTO customer = new CustomerDTO();
        customer.setId(1L);
        customer.setFirstName("Anna");
        customer.setLastName("Ivanova");
        customer.setEmail("anna@gmail.com");
        customer.setPhone("123456789");

        return ResponseEntity.ok(List.of(customer));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getById(@PathVariable Long id) {
        CustomerDTO customer = new CustomerDTO();
        customer.setId(id);
        customer.setFirstName("Anna");
        customer.setLastName("Ivanova");
        customer.setEmail("anna@gmail.com");
        customer.setPhone("123456789");

        return ResponseEntity.ok(customer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerDTO> update(@PathVariable Long id,
                                              @Valid @RequestBody CustomerDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok("Customer deleted with id: " + id);
    }

    @GetMapping("/{id}/rentals")
    public ResponseEntity<String> getRentals(@PathVariable Long id) {
        return ResponseEntity.ok("Rentals for customer with id: " + id);
    }
}