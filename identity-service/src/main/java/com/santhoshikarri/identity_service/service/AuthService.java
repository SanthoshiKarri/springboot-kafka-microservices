package com.santhoshikarri.identity_service.service;

import jakarta.servlet.http.HttpServletResponse;
import com.santhoshikarri.identity_service.dto.AuthRequest;
import com.santhoshikarri.identity_service.dto.SignUpRequest;
import com.santhoshikarri.identity_service.entity.UserCredential;

public interface AuthService {
    String saveUser(SignUpRequest userCredential);
    String generateToken(AuthRequest authRequest, HttpServletResponse response);
    void validateToken(String token);
}
