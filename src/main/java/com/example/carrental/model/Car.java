package com.example.carrental.model;

import jakarta.persistence.*;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;
    private Integer year;

    @Column(unique = true)
    private String licensePlate;

    @OneToMany(mappedBy = "car")
    private List<Rental> rentals;

    @ManyToMany
    @JoinTable(
            name = "car_category_relation",
            joinColumns = @JoinColumn(name = "car_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<CarCategory> categories;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public Car() {
    }

    public Long getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public Integer getYear() { return year; }
    public String getLicensePlate() { return licensePlate; }
    public List<Rental> getRentals() { return rentals; }
    public Set<CarCategory> getCategories() { return categories; }
    public Location getLocation() { return location; }

    public void setId(Long id) { this.id = id; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setModel(String model) { this.model = model; }
    public void setYear(Integer year) { this.year = year; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public void setCategories(Set<CarCategory> categories) { this.categories = categories; }
    public void setLocation(Location location) { this.location = location; }
}