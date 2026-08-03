package com.uber.RideHaling.Service;

import com.uber.RideHaling.PayLoad.RequestDTO.LocationPingDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.NearbyDriverResponseDto;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface LocationService {
    void updateDriverLocation(UUID driverId, @Valid LocationPingDto pingDto);

    List<NearbyDriverResponseDto> getNearbyDrivers(double latitude, double longitude, double radiusInKm);
}
