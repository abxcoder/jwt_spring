package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    // Public endpoint - accessible without authentication
    @GetMapping("/public/hello")
    public ResponseEntity<Map<String, String>> publicHello() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Hello! This is a public endpoint.");
        return ResponseEntity.ok(response);
    }

    // Protected endpoint - requires authentication
    @GetMapping("/protected/hello")
    public ResponseEntity<Map<String, String>> protectedHello(Authentication authentication) {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Hello " + authentication.getName() + "! This is a protected endpoint.");
        return ResponseEntity.ok(response);
    }

    // Admin only endpoint
    @GetMapping("/admin/hello")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, String>> adminHello() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Hello Admin! This endpoint is for admins only.");
        return ResponseEntity.ok(response);
    }
}
