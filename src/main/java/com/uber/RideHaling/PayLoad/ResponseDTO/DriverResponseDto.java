package com.uber.RideHaling.PayLoad.ResponseDTO;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
@Data
@NoArgsConstructor
public class DriverResponseDto {
    private UUID id;
    private UUID userId;
    private String availabilityStatus;
}
