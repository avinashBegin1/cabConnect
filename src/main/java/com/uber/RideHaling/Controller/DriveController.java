package com.uber.RideHaling.Controller;

import com.uber.RideHaling.Model.Enum.AvailabilityStatus;
import com.uber.RideHaling.PayLoad.RequestDTO.DriverRegistrationRequestDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.DriverResponseDto;
import com.uber.RideHaling.Security.JwtUtil;
import com.uber.RideHaling.Service.DriverService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/drivers")
public class DriveController {
    @Autowired
    private DriverService driverService;
    @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<DriverResponseDto> register(
            @Valid @RequestBody DriverRegistrationRequestDto driverRegistrationRequestDto,
            @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        //Extract the userId securely from the token claims
        String userIdString = jwtUtil.extractAllClaims(token).get("userId", String.class);
        UUID secureUserId = UUID.fromString(userIdString);
        DriverResponseDto response=driverService.registerDriver(secureUserId,driverRegistrationRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{driverId}/status")
    public ResponseEntity<DriverResponseDto> updateStatus(
            @PathVariable UUID driverId,
            @RequestParam AvailabilityStatus status,
            @RequestHeader("Authorization") String authHeader)
    {
        DriverResponseDto responseDto=driverService.toggleAvailability(driverId,status);
        return  ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }
}
