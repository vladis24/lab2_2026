package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Entity
@Table(name = "city")
@Data
public class City {
    @Id
    private String city_id;

    private String display_name;

    @Column(insertable = false, updatable = false)
    private OffsetDateTime created_at;
}