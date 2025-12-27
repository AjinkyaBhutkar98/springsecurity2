package com.example.springsecurity.service.impl;

import com.example.springsecurity.dto.LoginDto;
import com.example.springsecurity.entity.User;
import com.example.springsecurity.service.AuthService;
import com.example.springsecurity.service.JwtService;
import com.example.springsecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public String getToken(LoginDto loginDto) {

        Authentication authentication=authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(loginDto.getEmail(),loginDto.getPassword()));

        User user=(User)authentication.getPrincipal();

        return jwtService.generateAccessToken(user);
    }
}
