package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Set; // ОСЬ ЦЕЙ ІМПОРТ ВИПРАВЛЯЄ ПОМИЛКУ

@Entity
@Table(name = "user_profile") // Переконайся, що назва збігається з БД
@Data
public class User {

    @Id
    private String id;

    private String username;
    private String password;
    private String name;
    private String email;

    // Зв'язок "багато-до-багатьох" з ролями
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles;
}