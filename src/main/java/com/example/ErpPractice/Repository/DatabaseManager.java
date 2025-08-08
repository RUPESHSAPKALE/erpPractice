package com.example.ErpPractice.Repository;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.stereotype.Component;

@Component
public class DatabaseManager {
	
	private static final String dbUrl = "jdbc:mysql://localhost:3306/erp_practice";
    private static final String dbUsername = "root";
    private static final String dbPassword = "Rupesh@123";

	    public  Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
	    }
}
