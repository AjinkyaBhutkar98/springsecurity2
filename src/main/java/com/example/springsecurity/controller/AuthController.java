package com.example.springsecurity.controller;

import com.example.springsecurity.dto.LoginDto;
import com.example.springsecurity.dto.SignUpDto;
import com.example.springsecurity.dto.UserDto;
import com.example.springsecurity.service.AuthService;
import com.example.springsecurity.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signUp(@RequestBody SignUpDto signUpDto){

        UserDto userDto=userService.signUp(signUpDto);

        return new ResponseEntity<>(userDto, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> logIn(@RequestBody LoginDto loginDto, HttpServletRequest request, HttpServletResponse response){

        String token=authService.getToken(loginDto);

        Cookie cookie=new Cookie("token",token);
        cookie.setHttpOnly(true);
//        cookie.setSecure(true); only for https urls and in production

        response.addCookie(cookie);

        return ResponseEntity.ok(token);
    }
}
