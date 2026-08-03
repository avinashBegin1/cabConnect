package com.uber.RideHaling.Service;

import com.uber.RideHaling.Model.Enum.Role;
import com.uber.RideHaling.PayLoad.RequestDTO.LoginRequestDto;
import com.uber.RideHaling.PayLoad.RequestDTO.RegisterRequestDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.UserProfileDto;
import jakarta.validation.Valid;

import java.util.UUID;

public interface AuthService {
    String register(@Valid RegisterRequestDto registerRequestDto, Role role);

    String login(@Valid LoginRequestDto loginRequestDto);

    UserProfileDto getUserProfile(UUID secureUserId);
}
