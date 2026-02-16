package com.example.vehical.rental.controller;

import com.example.vehical.rental.model.User;
import com.example.vehical.rental.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    // Register new user
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        System.out.println("******************Controler register *****************");
        User registeredUser = userService.register(user);
        return ResponseEntity.ok(registeredUser);
    }

    // Login (simple version, JWT can be added later)
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User loginRequest) {

        return userService.findByEmail(loginRequest.getEmail())
                .filter(user -> userService.matchesPassword(loginRequest.getPassword(), user.getPassword()))
                .map(u -> ResponseEntity.ok("Login successful"))
                .orElse(ResponseEntity.status(401).body("Invalid email or password"));
    }

}

