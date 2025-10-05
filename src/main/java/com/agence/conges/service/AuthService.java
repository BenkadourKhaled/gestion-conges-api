package com.agence.conges.service;

import com.agence.conges.dto.request.LoginRequest;
import com.agence.conges.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse login(LoginRequest request);
}
