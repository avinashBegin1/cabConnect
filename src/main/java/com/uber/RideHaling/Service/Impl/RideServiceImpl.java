package com.uber.RideHaling.Service.Impl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper; // FIX: Correct Jackson import
import com.uber.RideHaling.Exception.RideException;
import com.uber.RideHaling.Model.Enum.RideStatus;
import com.uber.RideHaling.Model.Ride;
import com.uber.RideHaling.PayLoad.Events.RideRequestedEvent;
import com.uber.RideHaling.PayLoad.RequestDTO.RideRequestDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.RideResponseDto;
import com.uber.RideHaling.Repository.RideRepository;
import com.uber.RideHaling.Service.RideService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j; // FIX: Added for professional logging
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
public class RideServiceImpl implements RideService {
    @Autowired
    RideRepository rideRepository;
    @Autowired
    private ModelMapper modelMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private static final String TOPIC_NAME = "ride_events";
    public RideServiceImpl(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional
    public RideResponseDto requestRide(UUID userID, RideRequestDto rideRequestDto) {
        Ride ride=new Ride();
        ride.setRiderId(userID);//this is userid which will be riderID that is every ride is firstly user
        ride.setPickupLat(rideRequestDto.getPickupLat());
        ride.setPickupLng(rideRequestDto.getPickupLng());
        ride.setDropoffLat(rideRequestDto.getDropoffLat());
        ride.setDropoffLng(rideRequestDto.getDropoffLng());
        ride.setStatus(RideStatus.REQUESTED);
        Ride savedRide=rideRepository.save(ride);
        try{
            RideRequestedEvent event= new RideRequestedEvent(
                    savedRide.getId(),
                        userID,
            savedRide.getStatus().name(),
                    savedRide.getPickupLat(),
                    savedRide.getPickupLng()
            );
            String jsonEvent=objectMapper.writeValueAsString(event);
            kafkaTemplate.send(TOPIC_NAME, jsonEvent);
            System.out.println("Kafka Event Published: " + jsonEvent);

        }
        catch (JsonProcessingException e){
            System.err.println("Failed to serialize Kafka event: " + e.getMessage());

        }
        return new RideResponseDto(savedRide);
    }

    @Override
    @Transactional
    public RideResponseDto acceptRide(UUID rideId, UUID driverId) {
        Ride ride= rideRepository.findById(rideId)
                .orElseThrow(()->new RideException.RideNotFoundException("Ride not found"));
    if(ride.getStatus()!=RideStatus.REQUESTED)
    {
        throw new RideException.InvalidRideStateException("Ride is no longer available");
    }
    ride.setStatus(RideStatus.ACCEPTED);
    ride.setDriverId(driverId);
    return new RideResponseDto(rideRepository.save(ride));
    }

    @Override
    @Transactional
    public RideResponseDto startRide(UUID rideId, UUID driverId) {
        Ride ride= rideRepository.findById(rideId)
                .orElseThrow(()->new RideException.RideNotFoundException("Ride not found"));
     if(!driverId.equals(ride.getDriverId()))
     {
         throw new SecurityException("Unauthorized driver");
     }
     if(ride.getStatus()!=RideStatus.ACCEPTED)
     {
         throw  new RideException.InvalidRideStateException("Ride must be ACCEPTED before starting.");
     }
     ride.setStatus(RideStatus.IN_PROGRESS);
     return new RideResponseDto(rideRepository.save(ride));
    }

    @Override
    @Transactional
    public RideResponseDto endRide(UUID rideId, UUID driverId) {
        Ride ride= rideRepository.findById(rideId)
                .orElseThrow(()->new RideException.RideNotFoundException("Ride not found"));
        if(!driverId.equals(ride.getDriverId()))
        {
            throw new SecurityException("Unauthorized driver");
        }
        if(ride.getStatus()!=RideStatus.IN_PROGRESS)
        {
            throw  new RideException.InvalidRideStateException("Ride must be IN_PROGRESS to end.");
        }
        ride.setStatus(RideStatus.COMPLETED);
        return new RideResponseDto(rideRepository.save(ride));
    }

    @Override
    @Transactional
    public RideResponseDto cancelRide(UUID rideId, UUID userID) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RideException.RideNotFoundException("Ride not found"));

        // Security Defense: Ensure the person canceling is the rider who requested it
        if (!userID.equals(ride.getRiderId())) {
            throw new SecurityException("Unauthorized to cancel this ride");
        }
        if(ride.getStatus()!=RideStatus.ACCEPTED && ride.getStatus()!=RideStatus.REQUESTED)
        {
            throw  new RideException.InvalidRideStateException("Ride cannot be canceled at this stage.");
        }
        ride.setStatus(RideStatus.CANCELLED);
        return new  RideResponseDto(rideRepository.save(ride));
    }
}
