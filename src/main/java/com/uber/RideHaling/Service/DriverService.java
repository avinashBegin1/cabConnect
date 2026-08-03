package com.uber.RideHaling.Service;

import com.uber.RideHaling.Model.Enum.AvailabilityStatus;
import com.uber.RideHaling.PayLoad.RequestDTO.DriverRegistrationRequestDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.DriverResponseDto;
import jakarta.validation.Valid;

import java.util.UUID;

public interface DriverService {
    DriverResponseDto registerDriver(UUID secureUserId,@Valid DriverRegistrationRequestDto driverRegistrationRequestDto);

    DriverResponseDto toggleAvailability(UUID driverId, AvailabilityStatus status);
    public void findAndNotifyNearbyDrivers(UUID rideId, double pickupLat, double pickupLng);
}
