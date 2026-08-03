package com.uber.RideHaling.PayLoad.RequestDTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RideRequestDto {
    @NotNull
    private Double pickupLat;
    @NotNull
    private Double pickupLng;
    @NotNull
    private Double dropoffLat;
    @NotNull
    private Double dropoffLng;
}
