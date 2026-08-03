package com.uber.RideHaling.PayLoad.Events;

import java.util.UUID;

public record RideRequestedEvent(UUID rideId,
                                 UUID riderId,
                                 String status,
                                 double pickupLat,
                                 double pickupLng) {
}
