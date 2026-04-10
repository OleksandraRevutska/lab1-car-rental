package com.example.carrental.model;

import java.time.LocalDate;

public class Rental {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public Rental() {}

    public Rental(Long id, LocalDate startDate, LocalDate endDate, String status) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getStatus() { return status; }
}