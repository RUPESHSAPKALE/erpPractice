package com.example.ErpPractice.jwt;

import java.io.IOException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;


import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
@Order(1)
public class JwtAuthFilter implements Filter{
	
	private final JwtUtil jwtUtil;

    @Autowired
    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Set CORS headers for frontend
        httpResponse.setHeader("Access-Control-Allow-Origin", "http://localhost:3000");
        httpResponse.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        httpResponse.setHeader("Access-Control-Allow-Headers", "Authorization, Content-Type");
        httpResponse.setHeader("Access-Control-Allow-Credentials", "true");

        // Allow preflight requests to pass through without JWT checks
        if ("OPTIONS".equalsIgnoreCase(httpRequest.getMethod())) {
            httpResponse.setStatus(HttpServletResponse.SC_OK);
            return;
        }
        
        String path = httpRequest.getRequestURI();
        boolean responseSentByFilter = false;

        try {
            // Define which paths are protected and require JWT validation
            // Allow authenticateUser endpoints without JWT
            if (!path.startsWith("/authenticateUser")) {
                String authHeader = httpRequest.getHeader("Authorization");
                System.out.println("Auth Header: " + authHeader);
                
                if (authHeader != null && authHeader.startsWith("Bearer ")) {
                    String token = authHeader.substring(7);
                    String username = jwtUtil.validateTokenAndGetUsername(token);
                    System.out.println("Username from token: " + username);
                    
                    if (username == null) {
                        httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired JWT token.");
                        responseSentByFilter = true;
                    }
                } else {
                    // Authorization header missing or not Bearer for a protected route
                    httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Authorization header is missing or not Bearer for protected resource.");
                    responseSentByFilter = true;
                }
            }

            // If the response was not sent by this filter, continue with the chain
            if (!responseSentByFilter) {
                chain.doFilter(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (!responseSentByFilter) {
                httpResponse.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Internal server error.");
            }
        }
    }

}
