package com.springboot.blog.service;

import com.springboot.blog.paylod.LogInDto;
import com.springboot.blog.paylod.RegisterDto;

public interface AuthService {

    String login(LogInDto logInDto);

    String register(RegisterDto registerDto);
}
