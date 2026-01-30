package com.example.repo;

import org.springframework.stereotype.Service;
import com.entity.User;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register user (NO encryption)
    public User registerUser(User user) {

        // Store password as plain text
        user.setPassword(user.getPassword());

        // Mark user as verified
        user.setVerified(true);

        return userRepository.save(user);
    }

    // Find user by email
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Login check (plain password comparison)
    public boolean login(String email, String password) {
        User user = userRepository.findByEmail(email);

        if (user != null && user.isVerified()) {
            return user.getPassword().equals(password);
        }
        return false;
    }
}
