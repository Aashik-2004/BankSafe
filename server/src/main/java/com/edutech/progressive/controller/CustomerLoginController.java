package com.edutech.progressive.controller;

import com.edutech.progressive.dto.LoginRequest;
import com.edutech.progressive.dto.LoginResponse;
import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.exception.CustomerAlreadyExistsException;
import com.edutech.progressive.jwt.JwtUtil;
import com.edutech.progressive.service.CustomerLoginService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerLoginController {

    private final CustomerLoginService customerLoginService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Autowired
    public CustomerLoginController(
            CustomerLoginService customerLoginService,
            AuthenticationManager authenticationManager,
            JwtUtil jwtUtil) {

        this.customerLoginService = customerLoginService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<Customers> registerUser(
            @RequestBody Customers user) {

        try {

            Customers savedUser =
                    customerLoginService.createUser(user);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedUser);

        } catch (CustomerAlreadyExistsException e) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .build();

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(
            @RequestBody LoginRequest loginRequest) {

        if (loginRequest.getUsername() == null
                || loginRequest.getPassword() == null) {

            return ResponseEntity.badRequest().build();
        }

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()));

            Customers user =
                    customerLoginService.getUserByName(
                            loginRequest.getUsername());

            String token = jwtUtil.generateToken(
                    user.getUsername());

            LoginResponse response = new LoginResponse(
                    token,
                    user.getRole(),
                    user.getCustomerId());

            return ResponseEntity.ok(response);

        } catch (AuthenticationException e) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid username or password");
        }
    }
}