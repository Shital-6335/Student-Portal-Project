package com.example.StudentPortal.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.StudentPortal.entity.User;
import com.example.StudentPortal.repository.UserRepository;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000") // Allows React to connect
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // --- SIGNUP ENDPOINT ---
    @PostMapping("/signup")
    public ResponseEntity<?> register(@RequestBody User user) {
        // Check if user already exists
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                 .body("Email is already registered!");
        }
        // Save new user
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    // --- LOGIN ENDPOINT ---
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            // Check if password matches (Plain text for now)
            if (existingUser.get().getPassword().equals(user.getPassword())) {
                return ResponseEntity.ok(existingUser.get());
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                     .body("Invalid Password!");
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                             .body("User not found!");
    }
}