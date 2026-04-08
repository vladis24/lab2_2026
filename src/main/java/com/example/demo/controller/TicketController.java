package com.example.demo.controller;
import com.example.demo.entity.Ticket;
import com.example.demo.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    @Autowired private TicketService service;
    @GetMapping public List<Ticket> getAll() { return service.findAll(); }
    @GetMapping("/user/{userId}") public List<Ticket> getByUserId(@PathVariable String userId) { return service.findByUserId(userId); }
    @PostMapping public Ticket create(@RequestBody Ticket ticket) { return service.save(ticket); }
}