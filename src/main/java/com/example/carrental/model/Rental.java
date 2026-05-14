package com.example.carrental.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "rentals")
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private RentalStatus status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "car_id")
    private Car car;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public Rental() {
    }

    public Long getId() { return id; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public RentalStatus getStatus() { return status; }
    public Customer getCustomer() { return customer; }
    public Car getCar() { return car; }
    public Location getLocation() { return location; }

    public void setId(Long id) { this.id = id; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setStatus(RentalStatus status) { this.status = status; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setCar(Car car) { this.car = car; }
    public void setLocation(Location location) { this.location = location; }
}