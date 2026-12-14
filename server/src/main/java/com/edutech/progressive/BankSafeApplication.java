
package com.edutech.progressive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankSafeApplication {

    public static void main(String[] args) {
        // Application entry point - prints a welcome message and starts the Spring Boot application.
        System.out.println("Welcome to BankSafe - Progressive Banking System");
        
        SpringApplication.run(BankSafeApplication.class, args);
    }
}