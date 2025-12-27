package com.example.springsecurity.service;


import com.example.springsecurity.dto.SignUpDto;
import com.example.springsecurity.dto.UserDto;
import com.example.springsecurity.entity.User;
import com.example.springsecurity.repo.UserRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements UserDetailsService {


    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepo.findByEmail(username).orElseThrow(()->new RuntimeException("User Details not found"));
    }

    public UserDto signUp(SignUpDto signUpDto) {

        Optional<User> user=userRepo.findByEmail(signUpDto.getEmail());

        if(user.isPresent()){
            throw new BadCredentialsException("User already exists with email: "+signUpDto.getEmail());
        }
       User saveUser=modelMapper.map(signUpDto,User.class);
       saveUser.setPassword(bCryptPasswordEncoder.encode(signUpDto.getPassword()));
        userRepo.save(saveUser);

        return modelMapper.map(saveUser, UserDto.class);

    }
}
