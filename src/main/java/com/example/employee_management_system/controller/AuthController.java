package com.example.employee_management_system.controller;

import com.example.employee_management_system.dtos.LoginRequestDto;
import com.example.employee_management_system.dtos.LoginResponseDto;
import com.example.employee_management_system.dtos.UserRequestDto;
import com.example.employee_management_system.dtos.UserResponseDto;
import com.example.employee_management_system.service.UserService;
import jakarta.validation.Valid;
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
    @PostMapping("/user")
    public ResponseEntity<UserResponseDto> user(@Valid @RequestBody UserRequestDto userRequestDto) {
        UserResponseDto dto = userService.userResponseDto(userRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto requestDto) {
        return  ResponseEntity.ok(userService.login(requestDto));
    }
}
