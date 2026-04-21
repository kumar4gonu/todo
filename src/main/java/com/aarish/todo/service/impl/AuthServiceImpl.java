package com.aarish.todo.service.impl;

import com.aarish.todo.dto.LoginDto;
import com.aarish.todo.dto.RegisterDto;
import com.aarish.todo.entity.Role;
import com.aarish.todo.entity.User;
import com.aarish.todo.exception.TodoApiException;
import com.aarish.todo.repository.RoleRepository;
import com.aarish.todo.repository.UserRepository;
import com.aarish.todo.security.JwtTokenProvider;
import com.aarish.todo.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;


@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private RoleRepository roleRepository;
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private AuthenticationManager authenticationManager;

    private JwtTokenProvider jwtTokenProvider;


    @Override
    public String register(RegisterDto registerDto) {

        //check username is already exists in database

        if(userRepository.existsByUsername(registerDto.getUsername()))
            throw new TodoApiException(HttpStatus.BAD_REQUEST, "Username already exists!");

        //check email is already exists in database

        if(userRepository.existsByEmail(registerDto.getEmail()))
            throw new TodoApiException(HttpStatus.BAD_REQUEST, "User email id already exists!");

        User user = new User();
        user.setEmail(registerDto.getEmail());
        user.setName(registerDto.getName());
        user.setUsername(registerDto.getUsername());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        Set<Role> roles = new HashSet<>();
        Role userRole = roleRepository.findByName("ROLE_USER");
        roles.add(userRole);

        user.setRoles(roles);
        userRepository.save(user);


        return "User Registered Successfully!.";
    }

    @Override
    public String login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getUsernameOrEmail(),
                        loginDto.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtTokenProvider.generateToken(authentication);

        return token;
    }
}
