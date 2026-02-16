package com.example.vehical.rental.service;

import com.example.vehical.rental.model.User;
import com.example.vehical.rental.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean matchesPassword(String raw, String encoded) {
        return passwordEncoder.matches(raw, encoded);
    }

    // Register new user
    public User register(User user) {
        System.out.println("******************Service register *****************");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setVerified(false);
        user.setRole("ROLE_USER");
        System.out.println("*********************************");
        System.out.println("email: "+user.getEmail());
        System.out.println("pwd: "+user.getPassword());
        System.out.println("**********************************");
        return userRepository.save(user);
    }

    // Find user by email
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Find user by ID
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

//    public boolean matchesPassword(String password, String password1) {
//        return false;
//    }

}

