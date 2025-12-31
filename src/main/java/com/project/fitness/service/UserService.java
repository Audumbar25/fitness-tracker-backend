package com.project.fitness.service;

import com.project.fitness.DTO.RegisterRequestDTO;
import com.project.fitness.DTO.RegisterResponseDTO;
import com.project.fitness.Model.User;
import com.project.fitness.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User registerUser(@Valid RegisterRequestDTO registerDTO) {

        if(userRepository.existsByEmail(registerDTO.getEmail())){
            throw new RuntimeException("User Is Already Registered With A Current EmailID");
        }

        User user=new User();
        user.setEmail(registerDTO.getEmail());
        user.setFirstName(registerDTO.getFirstName());
        user.setLastName(registerDTO.getLastName());
        user.setPassword(registerDTO.getPassword());

        return userRepository.save(user);
    }
}
