package com.example.carrental.model;

import jakarta.persistence.*;

@Entity
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String address;

    public Location() {}

    public Location(Long id, String city, String address) {
        this.id = id;
        this.city = city;
        this.address = address;
    }

    // --- GETTERS ---
    public Long getId() { return id; }
    public String getCity() { return city; }
    public String getAddress() { return address; }

    // --- SETTERS ---
    public void setId(Long id) { this.id = id; }
    public void setCity(String city) { this.city = city; }
    public void setAddress(String address) { this.address = address; }
}