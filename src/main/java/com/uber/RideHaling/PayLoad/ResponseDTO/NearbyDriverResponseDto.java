package com.uber.RideHaling.PayLoad.ResponseDTO;

import java.util.UUID;

public class NearbyDriverResponseDto {
    private UUID driverId;
    private Double distanceKm;
    private Double latitude;
    private Double longitude;

    public NearbyDriverResponseDto(UUID driverId, Double distanceKm, Double latitude, Double longitude) {
        this.driverId = driverId;
        this.distanceKm = distanceKm;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
