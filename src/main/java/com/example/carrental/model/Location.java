package com.example.carrental.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;

    private String address;

    @OneToMany(mappedBy = "location")
    private List<Car> cars;

    @OneToMany(mappedBy = "location")
    private List<Rental> rentals;

    public Location() {
    }

    public Location(Long id, String city, String address) {
        this.id = id;
        this.city = city;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}
