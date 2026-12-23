
package com.spendsmart.spendsmart.service;

import com.spendsmart.spendsmart.entity.User;
import com.spendsmart.spendsmart.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor Injection
    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new user
    public User registerUser(User user) {

        // Check whether email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email is already registered");
        }

        // Hash the password using BCrypt
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        // Save user in database
        return userRepository.save(user);
    }
}
