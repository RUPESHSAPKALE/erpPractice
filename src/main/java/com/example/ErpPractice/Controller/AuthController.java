package com.example.ErpPractice.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.Entity.User;
import com.example.ErpPractice.Service.AuthService;
import com.example.ErpPractice.jwt.JwtUtil;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/authenticateUser")
public class AuthController {
	
	@Autowired
    private AuthService authservice;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    // Login endpoint
    @GetMapping("/{username}/{password}")
    public ResponseEntity<Map<String, Object>> authenticateUser(
            @PathVariable String username,
            @PathVariable String password) {
        
        Map<String, Object> response = new HashMap<>();
        Map<String, Object> userData = authservice.authenticateUser(username, password);
        
        if (!userData.isEmpty()) {
            // Generate JWT token
            String token = jwtUtil.generateToken(username);
            
            response.put("status", "success");
            response.put("data", userData);
            response.put("token", token);
            
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Invalid credentials");
            
            return ResponseEntity.status(401).body(response);
        }
    }
    
    // Logout endpoint
    @PostMapping("/logout/{userId}")
    public ResponseEntity<String> logoutUser(@PathVariable Long userId) {
        try {
        	authservice.logoutUser(userId);
            return ResponseEntity.ok("Logout successful");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Logout failed");
        }
    }
    
    // Get all users (for debugging)
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = authservice.getLoggedInUsers();
        return ResponseEntity.ok(users);
    }
    
    
    // Get logged in users
//    @GetMapping("/loggedInUsers")
//    public ResponseEntity<List<User>> getLoggedInUsers() {
//        List<User> loggedInUsers = authservice.getLoggedInUsers();
//        return ResponseEntity.ok(loggedInUsers);
//    }
    
    
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestParam String username, @RequestParam String password) {
        try {
        	authservice.createUser(username, password);
            return ResponseEntity.ok("User created successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("User creation failed: " + e.getMessage());
        }
    }

}
