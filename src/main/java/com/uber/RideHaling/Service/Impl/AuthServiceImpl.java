package com.uber.RideHaling.Service.Impl;

import com.uber.RideHaling.Model.Enum.Role;
import com.uber.RideHaling.Model.User;
import com.uber.RideHaling.PayLoad.RequestDTO.LoginRequestDto;
import com.uber.RideHaling.PayLoad.RequestDTO.RegisterRequestDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.UserProfileDto;
import com.uber.RideHaling.Repository.UserRepository;
import com.uber.RideHaling.Security.JwtUtil;
import com.uber.RideHaling.Service.AuthService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public String register(RegisterRequestDto registerRequestDto, Role role) {

        if (userRepository.findByEmail(registerRequestDto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setEmail(registerRequestDto.getEmail());
        user.setRole(role);
        user.setPasswordHash(passwordEncoder.encode(registerRequestDto.getPassword()));
        userRepository.save(user);
        return jwtUtil.generateToken(user);
    }

    @Override
    public String login(LoginRequestDto loginRequestDto) {
        User user = userRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(loginRequestDto.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Wrong Password");
        }
        return jwtUtil.generateToken(user);
    }

    @Override
    public UserProfileDto getUserProfile(UUID secureUserId) {
        User user = userRepository.findById(secureUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserProfileDto(user.getId(),user.getEmail(),user.getRole().name());
    }
}
