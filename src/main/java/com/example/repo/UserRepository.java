package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email
    User findByEmail(String email);
}
