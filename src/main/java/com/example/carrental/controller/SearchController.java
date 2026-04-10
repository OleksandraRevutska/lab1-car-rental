package com.example.carrental.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search")
public class SearchController {

    @GetMapping("/cars")
    public String cars() {
        return "Search cars OK";
    }

    @GetMapping("/customers")
    public String customers() {
        return "Search customers OK";
    }

    @GetMapping("/rentals")
    public String rentals() {
        return "Search rentals OK";
    }
}
