package com.swaply.auth.service;

import com.swaply.auth.dto.AuthRequest;
import com.swaply.auth.dto.AuthResponse;
import com.swaply.auth.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse authenticate(AuthRequest request);
}
