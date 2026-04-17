package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional; // ОБОВ'ЯЗКОВО ДОДАЙ ЦЕЙ ІМПОРТ

@Repository
public interface UserProfileRepository extends JpaRepository<User, String> { // Тут має бути User
    Optional<User> findByUsername(String username);
}