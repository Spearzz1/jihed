package com.jiheed.auth.controller;

import com.jiheed.auth.dto.AuthRequest;
import com.jiheed.auth.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private AuthService authService;

    @PostMapping("/token")
    public String getToken(@RequestBody AuthRequest authRequest) {
        authService.validateUser(authRequest.getUsername(), authRequest.getPassword());
        return authService.generateToken(authRequest.getUsername());
    }
}
