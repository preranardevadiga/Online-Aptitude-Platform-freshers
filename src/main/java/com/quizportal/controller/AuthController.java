package com.quizportal.controller;

import com.quizportal.dto.*;
import com.quizportal.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            JwtResponse response = authService.login(loginRequest);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse(false, "Invalid credentials");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        }
    }
    
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@Valid @RequestBody SignupRequest signupRequest) {
        try {
            // Check if email already exists
            if (authService.isEmailExists(signupRequest.getEmail())) {
                ErrorResponse errorResponse = new ErrorResponse(false, "Email already exists, please login");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
            }
            
            // Check if username already exists
            if (authService.isUsernameExists(signupRequest.getUsername())) {
                ErrorResponse errorResponse = new ErrorResponse(false, "Username already exists, please login");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
            }
            
            // Register user
            String message = authService.signup(signupRequest);
            
            // Return success response with user data
            Map<String, Object> userData = new HashMap<>();
            userData.put("username", signupRequest.getUsername());
            userData.put("email", signupRequest.getEmail());
            userData.put("fullName", signupRequest.getFullName());
            
            SuccessResponse successResponse = new SuccessResponse(true, message, userData);
            return ResponseEntity.status(HttpStatus.CREATED).body(successResponse);
            
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse(false, e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }
    
    @GetMapping("/check-email")
    public ResponseEntity<?> checkEmail(@RequestParam String email) {
        boolean exists = authService.isEmailExists(email);
        Map<String, Object> response = new HashMap<>();
        response.put("exists", exists);
        response.put("message", exists ? "Email already exists" : "Email available");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/check-username")
    public ResponseEntity<?> checkUsername(@RequestParam String username) {
        boolean exists = authService.isUsernameExists(username);
        Map<String, Object> response = new HashMap<>();
        response.put("exists", exists);
        response.put("message", exists ? "Username already exists" : "Username available");
        return ResponseEntity.ok(response);
    }
}
