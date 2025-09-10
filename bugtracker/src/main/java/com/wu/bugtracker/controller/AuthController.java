package com.wu.bugtracker.controller;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.entity.User;
import com.wu.bugtracker.security.JwtUtil;
import com.wu.bugtracker.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;
    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userService=userService;
    }
    @PostMapping("/signup")
    public MessageResponseDTO signup(@RequestBody User user) {
        MessageResponseDTO savedUser = userService.saveUser(user);  // UserService mein user save karne ka logic hona chahiye
        System.out.println(savedUser);
        return savedUser;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.get("email"), loginRequest.get("password"))
        );

        String token = jwtUtil.generateToken(authentication.getName());
        return Map.of("token", token);
    }
}
