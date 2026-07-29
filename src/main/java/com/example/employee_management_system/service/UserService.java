package com.example.employee_management_system.service;

import com.example.employee_management_system.dtos.LoginRequestDto;
import com.example.employee_management_system.dtos.LoginResponseDto;
import com.example.employee_management_system.dtos.UserRequestDto;
import com.example.employee_management_system.dtos.UserResponseDto;
import com.example.employee_management_system.entity.UserEntity;
import com.example.employee_management_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;

    public UserResponseDto userResponseDto(UserRequestDto userRequestDto) {
        if(userRepository.existsByEmail(userRequestDto.getEmail())) {
            throw new RuntimeException("email already exists");
        }
        UserEntity user = new UserEntity();
        user.setUserName(userRequestDto.getUserName());
        user.setEmail(userRequestDto.getEmail());
        user.setRole(userRequestDto.getRole());
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));

        UserEntity savedUser =  userRepository.save(user);
        UserResponseDto dto = new UserResponseDto();
        dto.setId(savedUser.getId());
        dto.setUserName(savedUser.getUserName());
        dto.setRole(savedUser.getRole());
        dto.setEmail(savedUser.getEmail());

        return dto;
    }
    public LoginResponseDto login(LoginRequestDto requestDto) {
        UserEntity user = userRepository.findByEmail(requestDto.getEmail()).
                orElseThrow(()->new RuntimeException("user not found"));
         if(!passwordEncoder.matches(requestDto.getPassword(), user.getPassword())){
             throw new RuntimeException("Invalid password");
         }
        LoginResponseDto responseDto = new LoginResponseDto();
         responseDto.setToken(jwtService.generateToken(user));
         return responseDto;
    }
}
