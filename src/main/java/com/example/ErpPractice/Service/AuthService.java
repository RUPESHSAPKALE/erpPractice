package com.example.ErpPractice.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.Entity.User;
import com.example.ErpPractice.Repository.AuthRepo;

@Service
public class AuthService {
	
	  @Autowired
	    private AuthRepo authrepo;
	    
	    // Authenticate user
	    public Map<String, Object> authenticateUser(String username, String password) {
	        Map<String, Object> result = new HashMap<>();
	        try {
	            System.out.println("Attempting to authenticate user: " + username);
	            Optional<User> userOpt = authrepo.findByUsername(username);
	            if (userOpt.isPresent()) {
	                User user = userOpt.get();
	                System.out.println("User found: " + user.getUsername() + ", Active: " + user.isActive());
	                // Check if user is active
	                if (user.isActive()) {
	                    user.setLoggedIn(true);
	                    user.setLastLoginDate(LocalDateTime.now());
	                    authrepo.save(user);
	                    result.put("id", user.getId());
	                    result.put("username", user.getUsername());
	                    result.put("is_active", user.isActive());
	                    result.put("is_loggedin", user.isLoggedIn());
	                    result.put("created_date", user.getCreatedDate());
	                    result.put("last_login_date", user.getLastLoginDate());
	                    System.out.println("Authentication successful for user: " + username);
	                } else {
	                    System.out.println("User is not active: " + username);
	                }
	            } else {
	                System.out.println("User not found: " + username);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            result.clear();
	        }
	        return result;
	    }
	    
	    // Logout user
	    public void logoutUser(Long userId) {
	        try {
	            Optional<User> userOpt = authrepo.findById(userId);
	            if (userOpt.isPresent()) {
	                User user = userOpt.get();
	                user.setLoggedIn(false);
	                authrepo.save(user);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    // Get logged in users
	    public List<User> getLoggedInUsers() {
	        return authrepo.findLoggedInUsers();
	    }
	    
	    // Create new user
	    public User createUser(String username, String password) {
	        if (authrepo.existsByUsername(username)) {
	            throw new RuntimeException("Username already exists");
	        }
	        User user = new User(username, password);
	        return authrepo.save(user);
	    }
	    
	    // Get user by ID
	    public Optional<User> getUserById(Long id) {
	        return authrepo.findById(id);
	    }
	    
	    // Get user by username
	    public Optional<User> getUserByUsername(String username) {
	        return authrepo.findByUsername(username);
	    }

}
