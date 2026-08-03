package com.uber.RideHaling.PayLoad.RequestDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class DriverRegistrationRequestDto {

    @NotBlank(message = "Vehicle plate is required")
    private String vehiclePlate;
}
