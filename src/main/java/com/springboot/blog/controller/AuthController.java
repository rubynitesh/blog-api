package com.springboot.blog.controller;

import com.springboot.blog.paylod.JWTAuthResponse;
import com.springboot.blog.paylod.LogInDto;
import com.springboot.blog.paylod.RegisterDto;
import com.springboot.blog.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
     private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    //build login REST API
    @PostMapping(value = {"/login","/signin"})
    public ResponseEntity<JWTAuthResponse> login(@RequestBody LogInDto logInDto)
    {
        String token =  authService.login(logInDto);
        JWTAuthResponse jwtAuthResponse = new JWTAuthResponse();
        jwtAuthResponse.setAccessToken(token);
        return ResponseEntity.ok(jwtAuthResponse);
    }

    //Build registar rest API
    @PostMapping(value = {"/register","/signup"})
    public ResponseEntity<String> registor(@RequestBody RegisterDto registerDto)
    {
        String resposne =  authService.register(registerDto);
        return new ResponseEntity<>(resposne, HttpStatus.CREATED);
    }
}
