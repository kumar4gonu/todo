package com.aarish.todo.service;


import com.aarish.todo.dto.LoginDto;
import com.aarish.todo.dto.RegisterDto;

public interface AuthService {

    String register(RegisterDto registerDto);

    String login(LoginDto loginDto);
}
