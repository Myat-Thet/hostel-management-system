package com.hostel.service;

import com.hostel.dto.AuthRequest;
import com.hostel.dto.AuthResponse;
import com.hostel.dto.RegisterRequest;

public interface AuthUserService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(AuthRequest request);
}
