package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.example.repo")
@EntityScan("com.entity")
public class Hotelbooking1Application {
    public static void main(String[] args) {
        SpringApplication.run(Hotelbooking1Application.class, args);
    }
}

