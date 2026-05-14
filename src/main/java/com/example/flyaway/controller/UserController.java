package com.example.flyaway.controller;

import com.example.flyaway.dto.UserDto;
import com.example.flyaway.dto.UserRegisterDto;
import com.example.flyaway.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@Valid @RequestBody UserRegisterDto dto) {
        UserDto response = userService.register(dto);
        return ResponseEntity.status(201).body(response);
    }
}

