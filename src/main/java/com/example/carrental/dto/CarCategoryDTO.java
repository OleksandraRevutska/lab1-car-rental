package com.example.carrental.dto;

import jakarta.validation.constraints.NotBlank;

public class CarCategoryDTO {

    private Long id;

    @NotBlank(message = "Category name cannot be empty")
    private String name;

    private String description;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}