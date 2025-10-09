package com.insightassist.insightassist_backend.service;


import com.insightassist.insightassist_backend.model.User;
import com.insightassist.insightassist_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    public User signup(String password, String name, String email, String department, String role) {
        // Check if email already exists
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already in use");
        }

        // Generate a unique username
        String username = generateUsername(name);

        // Create new user
        User user = new User(username, password, name, email, department, role);

        return userRepository.save(user);
    }

    private String generateUsername(String name) {
        String baseUsername = name.toLowerCase().replaceAll("\\s+", ".");
        String username = baseUsername;
        int counter = 1;

        while (userRepository.existsByUsername(username)) {
            username = baseUsername + counter;
            counter++;
        }

        return username;
    }
}
