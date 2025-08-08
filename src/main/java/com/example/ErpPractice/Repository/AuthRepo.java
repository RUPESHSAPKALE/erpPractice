package com.example.ErpPractice.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.Entity.User;


@Repository
public interface AuthRepo extends JpaRepository<User, Long> {
    
    // Find user by username
    Optional<User> findByUsername(String username);
    
    // Check if username exists
    boolean existsByUsername(String username);
    
    // Find active user by username and password
    @Query("SELECT u FROM User u WHERE u.username = :username AND u.password = :password AND u.isActive = true")
    Optional<User> findByUsernameAndPasswordAndActive(@Param("username") String username, @Param("password") String password);
    
    // Find logged in users
    @Query("SELECT u FROM User u WHERE u.isLoggedIn = true")
    List<User> findLoggedInUsers();
}