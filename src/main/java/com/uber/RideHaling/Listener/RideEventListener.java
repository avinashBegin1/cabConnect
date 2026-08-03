package com.uber.RideHaling.Listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.uber.RideHaling.PayLoad.Events.RideRequestedEvent;
import com.uber.RideHaling.Service.DriverService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class RideEventListener {
    private final ObjectMapper objectMapper;
    private final DriverService driverService;

    public RideEventListener(ObjectMapper objectMapper, DriverService driverService) {
        this.objectMapper = objectMapper;
        this.driverService = driverService;
    }

    @KafkaListener(topics = "ride_events", groupId = "ride-hailing-group")
    public void consumeRideRequest(String eventJson) {
        try {
            // 1. Parse the incoming JSON string back into the Event DTO
            RideRequestedEvent event = objectMapper.readValue(eventJson, RideRequestedEvent.class);

            // 2. Pass to the Driver Service domain logic
            System.out.println("🚨 [Driver Service] Caught Event for Ride ID: " + event.rideId());
            driverService.findAndNotifyNearbyDrivers(
                    event.rideId(),
                    event.pickupLat(),
                    event.pickupLng()
            );

        } catch (JsonProcessingException e) {
            System.err.println("Deserialization failed: " + e.getMessage());
        }
    }
}
