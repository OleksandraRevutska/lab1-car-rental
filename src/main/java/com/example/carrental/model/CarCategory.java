package com.example.carrental.model;

import jakarta.persistence.*;

@Entity
@Table(name = "car_categories")
public class CarCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public CarCategory() {}
}