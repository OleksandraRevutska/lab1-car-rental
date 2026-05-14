package com.example.carrental.controller;

import com.example.carrental.dto.CarCategoryDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/car-categories")
public class CarCategoryController {

    @PostMapping
    public ResponseEntity<CarCategoryDTO> create(@Valid @RequestBody CarCategoryDTO dto) {
        dto.setId(1L);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<CarCategoryDTO>> getAll() {
        CarCategoryDTO category = new CarCategoryDTO();
        category.setId(1L);
        category.setName("Economy");
        category.setDescription("Affordable cars");

        return ResponseEntity.ok(List.of(category));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarCategoryDTO> getById(@PathVariable Long id) {
        CarCategoryDTO category = new CarCategoryDTO();
        category.setId(id);
        category.setName("Economy");
        category.setDescription("Affordable cars");

        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok("Category deleted with id: " + id);
    }

    @PostMapping("/cars/{id}/categories/{categoryId}")
    public ResponseEntity<String> addCategoryToCar(@PathVariable Long id,
                                                   @PathVariable Long categoryId) {
        return ResponseEntity.ok("Category " + categoryId + " added to car " + id);
    }

    @DeleteMapping("/cars/{id}/categories/{categoryId}")
    public ResponseEntity<String> removeCategoryFromCar(@PathVariable Long id,
                                                        @PathVariable Long categoryId) {
        return ResponseEntity.ok("Category " + categoryId + " removed from car " + id);
    }
}
