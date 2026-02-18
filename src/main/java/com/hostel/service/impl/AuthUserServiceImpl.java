package com.hostel.service.impl;

import org.springframework.stereotype.Service;
import com.hostel.dto.AuthRequest;
import com.hostel.dto.AuthResponse;
import com.hostel.dto.RegisterRequest;
import com.hostel.entity.AuthUser;
import com.hostel.repository.AuthUserRepository;
import com.hostel.service.AuthUserService;

@Service
public class AuthUserServiceImpl implements AuthUserService {

    private final AuthUserRepository userRepository;

    public AuthUserServiceImpl(AuthUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        AuthUser user = new AuthUser();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // encode in real project

        userRepository.save(user);

        return new AuthResponse(user.getId(), user.getEmail(), "User registered successfully");
    }

    @Override
    public AuthResponse login(AuthRequest request) {

        AuthUser user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        return new AuthResponse(user.getId(), user.getEmail(), "Login successful");
    }
}
