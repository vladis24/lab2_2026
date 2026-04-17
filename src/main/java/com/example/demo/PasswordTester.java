package com.example.demo;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTester {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String rawPassword = "password"; // Те, що ти пишеш в Postman

        // 1. Геруємо хеш
        String encodedPassword = encoder.encode(rawPassword);

        System.out.println("--- РЕЗУЛЬТАТ ---");
        System.out.println("Твій пароль: " + rawPassword);
        System.out.println("Захешований (встав це в базу): " + encodedPassword);

        // 2. Перевіряємо, чи підходить пароль до цього хешу
        boolean isMatch = encoder.matches(rawPassword, encodedPassword);
        System.out.println("Чи правильний хеш? : " + isMatch);
        System.out.println("-----------------");
    }
}