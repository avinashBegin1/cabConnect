package com.uber.RideHaling.PayLoad.RequestDTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LocationPingDto {
    @NotNull(message = "Latitude is required")
    private Double latitude;

    @NotNull(message = "Longitude is required")
    private Double longitude;
}