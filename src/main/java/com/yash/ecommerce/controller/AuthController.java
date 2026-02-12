package com.yash.ecommerce.controller;

import com.yash.ecommerce.dto.AuthRequest;
import com.yash.ecommerce.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        return authService.register(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
        return authService.login(
                request.getEmail(),
                request.getPassword()
        );
    }
}
