package com.uber.RideHaling.Controller;

import com.uber.RideHaling.PayLoad.RequestDTO.RideRequestDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.RideResponseDto;
import com.uber.RideHaling.Service.RideService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/rides")
public class RideController {
    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    @PostMapping("/request")
    public ResponseEntity<RideResponseDto> requstRide(
            @Valid @RequestBody RideRequestDto rideRequestDto,
            HttpServletRequest request) {
        UUID userID = UUID.fromString((String) request.getAttribute("userId"));
        RideResponseDto response = rideService.requestRide(userID, rideRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * this api is used by driver for accepting ride
     * @param rideRequestDto
     * @param rideId
     * @param request
     * @return RideResponseDto
     */
    @PutMapping("/{rideId}/accept")
    public ResponseEntity<RideResponseDto> acceptRide(
            @Valid @RequestBody RideRequestDto rideRequestDto,
            @PathVariable UUID rideId,
            HttpServletRequest request) {
        UUID driverId = UUID.fromString((String) request.getAttribute("userId"));
        RideResponseDto response = rideService.acceptRide(rideId, driverId);
        return ResponseEntity.ok(response);
    }

    /**
     * this api is used by driver for starting the ride
     *
     * @param rideId
     * @param request
     * @return RideResponseDto
     */
    @PutMapping("/{rideId}/start")
    public ResponseEntity<RideResponseDto> startRide(
            @PathVariable UUID rideId,
            HttpServletRequest request
    ){
        UUID driverId = UUID.fromString((String) request.getAttribute("userId"));
        RideResponseDto response = rideService.startRide(rideId, driverId);
        return ResponseEntity.ok(response);
    }
    @PutMapping("/{rideId}/end")
    public ResponseEntity<RideResponseDto> endRide(
            @PathVariable UUID rideId,
            HttpServletRequest request
    ){
        UUID driverId = UUID.fromString((String) request.getAttribute("userId"));
        RideResponseDto response = rideService.endRide(rideId, driverId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{rideId}/cancel")
    public ResponseEntity<RideResponseDto> cancelRide(
            @PathVariable UUID rideId,
            HttpServletRequest request
    ){
        UUID userID = UUID.fromString((String) request.getAttribute("userId"));
        RideResponseDto response = rideService.cancelRide(rideId, userID);
        return ResponseEntity.ok(response);
    }

}
