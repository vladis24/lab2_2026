package com.example.demo.controller;

import com.example.demo.entity.Flight;
import com.example.demo.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService service;

    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    @GetMapping
    public List<Flight> getAll() {
        return service.findAll();
    }

    @GetMapping("/number/{num}")
    public Flight getByNumber(@PathVariable String num) {
        return service.findByNumber(num);
    }

    // ОБОВ'ЯЗКОВО ДОДАЙ @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping
    public Flight create(@RequestBody Flight flight) {
        return service.save(flight);
    }
}