package com.uber.RideHaling.Controller;

import com.uber.RideHaling.PayLoad.RequestDTO.LocationPingDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.NearbyDriverResponseDto;
import com.uber.RideHaling.Service.LocationService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/locations")
public class LocationController {
    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping("/ping")
    public ResponseEntity<Void> pingLocation(
            @Valid @RequestBody LocationPingDto pingDto,
            HttpServletRequest request) {

        UUID driverId = UUID.fromString((String) request.getAttribute("userId"));
        locationService.updateDriverLocation(driverId, pingDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/nearby")
    ResponseEntity<List<NearbyDriverResponseDto>> getNearbyDrivers(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam(defaultValue = "5.0") double radiusInKm,
            HttpServletRequest request) {

        UUID driverId = UUID.fromString((String) request.getAttribute("userId"));
        List<NearbyDriverResponseDto> responseDtos = locationService.getNearbyDrivers(latitude, longitude, radiusInKm);
        return ResponseEntity.ok(responseDtos);
    }
}