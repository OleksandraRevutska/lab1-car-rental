package com.example.carrental.model;

public class Location {
    private Long id;
    private String city;
    private String address;

    public Location() {}

    public Location(Long id, String city, String address) {
        this.id = id;
        this.city = city;
        this.address = address;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCity() { return city; }
    public String getAddress() { return address; }
}