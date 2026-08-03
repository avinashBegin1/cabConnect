package com.uber.RideHaling.PayLoad.ResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@AllArgsConstructor
@Data
public class UserProfileDto {
    private UUID id;
    private String email;
    private String role;
}
