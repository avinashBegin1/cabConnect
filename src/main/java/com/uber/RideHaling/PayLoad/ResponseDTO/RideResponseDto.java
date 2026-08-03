package com.uber.RideHaling.PayLoad.ResponseDTO;

import com.uber.RideHaling.Model.Enum.RideStatus;
import com.uber.RideHaling.Model.Ride;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class RideResponseDto {
    private UUID rideId;
    private UUID riderId;
    private UUID driverId;
    private RideStatus status;
    public RideResponseDto(Ride ride)
    {
        this.rideId=ride.getId();
        this.riderId=ride.getRiderId();
        this.driverId=ride.getDriverId();
        this.status=ride.getStatus();
    }

}
