package com.agence.conges.service.impl;

import com.agence.conges.dto.request.LoginRequest;
import com.agence.conges.dto.response.AuthResponse;
import com.agence.conges.entity.Employe;
import com.agence.conges.security.jwt.JwtUtils;
import com.agence.conges.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        Employe employe = (Employe) authentication.getPrincipal();
        String jwt = jwtUtils.generateToken(employe);

        AuthResponse.UserInfo userInfo = new AuthResponse.UserInfo(
                employe.getId(),
                employe.getMatricule(),
                employe.getNomComplet(),
                employe.getEmail(),
                employe.getRole()
        );

        return new AuthResponse(jwt, userInfo);
    }
}
