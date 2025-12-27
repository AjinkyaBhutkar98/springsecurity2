package com.example.springsecurity.service;


import com.example.springsecurity.dto.LoginDto;

public interface AuthService {

    String getToken(LoginDto loginDto);
}
