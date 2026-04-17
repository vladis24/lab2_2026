package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Entity
@Table(name = "ticket")
@Data
public class Ticket {
    @Id
    @Column(name = "ticket_id")
    private String ticketId;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    private Flight flight;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // Назва поля має бути 'user'

    private String pnr;

    @Column(insertable = false, updatable = false)
    private OffsetDateTime created_at;
}