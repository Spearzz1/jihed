package com.jiheed.auth.service;

import com.jiheed.auth.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String generateToken(String username) {
        return jwtUtil.generateToken(username);
    }

    public void validateUser(String username, String password) {
        // Mock validation
        if (!"admin".equals(username) || !"password".equals(password)) {
            throw new RuntimeException("Invalid Access");
        }
    }
}
