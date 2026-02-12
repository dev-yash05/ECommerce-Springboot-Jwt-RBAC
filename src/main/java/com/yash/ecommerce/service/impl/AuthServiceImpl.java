package com.yash.ecommerce.service.impl;

import com.yash.ecommerce.entity.Role;
import com.yash.ecommerce.entity.User;
import com.yash.ecommerce.repository.RoleRepository;
import com.yash.ecommerce.repository.UserRepository;
import com.yash.ecommerce.security.JwtService;
import com.yash.ecommerce.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public String register(String name, String email, String password) {

        Role buyerRole = roleRepository.findByName("ROLE_BUYER")
                .orElseThrow();

        User user = User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode(password))
                .roles(Set.of(buyerRole))
                .build();

        userRepository.save(user);

        return jwtService.generateToken(email);
    }

    @Override
    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(email);
    }
}

