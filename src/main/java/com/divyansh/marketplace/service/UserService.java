package com.divyansh.marketplace.service;

import com.divyansh.marketplace.model.User;
import com.divyansh.marketplace.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // constructor injection
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 🔥 REGISTER USER (with hashing)
    public User registerUser(User user) {

        // 1. validation
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new RuntimeException("Email is required");
        }

        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new RuntimeException("Password is required");
        }

        // 2. duplicate email check
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // 3. 🔥 HASH PASSWORD
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 4. default role
        user.setRole("USER");

        // 5. save
        return userRepository.save(user);
    }

    // 🔐 LOGIN USER (with hash match)
    public User loginUser(String email, String password) {

        // 1. find user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. 🔥 MATCH HASHED PASSWORD
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // 3. return user
        return user;
    }

    // 📄 GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 🔍 GET USER BY EMAIL
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}