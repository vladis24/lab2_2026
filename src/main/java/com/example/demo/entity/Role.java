package com.example.demo.entity;
import jakarta.persistence.*; // ОСЬ ЦЕЙ ІМПОРТ ВИПРАВИТЬ ПОМИЛКУ
import lombok.Data;

@Entity
@Table(name = "roles")
@Data
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
}