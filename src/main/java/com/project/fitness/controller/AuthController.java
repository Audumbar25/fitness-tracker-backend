package com.project.fitness.controller;

import com.project.fitness.Constants.ApiConstants;
import com.project.fitness.DTO.RegisterRequestDTO;
import com.project.fitness.DTO.RegisterResponseDTO;
import com.project.fitness.Model.User;
import com.project.fitness.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApiConstants.AUTH)
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping(ApiConstants.REGISTER)
    public ResponseEntity<RegisterResponseDTO> registerUser(@Valid @RequestBody RegisterRequestDTO registerDTO){
        User savedUser=userService.registerUser(registerDTO);
        RegisterResponseDTO responseDTO= new
                RegisterResponseDTO(savedUser.getId(), "User Registered Successfully!");
        return new ResponseEntity<>(responseDTO,HttpStatus.CREATED);
    }
}
