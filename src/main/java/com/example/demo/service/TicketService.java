package com.example.demo.service;

import com.example.demo.entity.Ticket;
import com.example.demo.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public List<Ticket> findByUserId(String userId) {
        // Викликаємо оновлений метод
        return ticketRepository.findByUser_Id(userId);
    }

    public Ticket save(Ticket ticket) {
        return ticketRepository.save(ticket);
    }
}

