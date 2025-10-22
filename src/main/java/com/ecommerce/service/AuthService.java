package com.ecommerce.service;


import com.ecommerce.repository.UserRepository;
import com.ecommerce.entity.app_user;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Register new user
    public app_user registerUser(app_user user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER"); // Default role
        return userRepository.save(user);
    }

    // Optional: Check if email already exists
    public boolean emailExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    // Optional: Authenticate manually (not needed if using Spring Security login)
    public Optional<app_user> login(String email, String rawPassword) {
        // --- THIS IS THE CORRECTED PART ---
        // The variable should be of type Optional<User>, not Optional<org.apache.catalina.User>
        Optional<app_user> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            app_user user = userOpt.get(); // The cast is no longer needed
            if (passwordEncoder.matches(rawPassword, user.getPassword())) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
}