package com.uber.RideHaling.Service;

import com.uber.RideHaling.PayLoad.RequestDTO.RideRequestDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.RideResponseDto;
import jakarta.validation.Valid;

import java.util.UUID;

public interface RideService {
    RideResponseDto requestRide(UUID userID, @Valid RideRequestDto rideRequestDto);

    RideResponseDto acceptRide(UUID rideId, UUID driverId);

    RideResponseDto startRide(UUID rideId, UUID driverId);

    RideResponseDto endRide(UUID rideId, UUID driverId);

    RideResponseDto cancelRide(UUID rideId, UUID userID);
}
