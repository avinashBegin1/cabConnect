package com.uber.RideHaling.Service.Impl;

import com.uber.RideHaling.Exception.DriverNotFoundException;
import com.uber.RideHaling.Exception.IllegalDriverStateException;
import com.uber.RideHaling.Model.Driver;
import com.uber.RideHaling.Model.Enum.AvailabilityStatus;
import com.uber.RideHaling.PayLoad.RequestDTO.DriverRegistrationRequestDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.DriverResponseDto;
import com.uber.RideHaling.Repository.DriverRepository;
import com.uber.RideHaling.Service.DriverService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DriverServiceImpl implements DriverService {
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private ModelMapper modelMapper;
    private final StringRedisTemplate stringRedisTemplate;

    // The exact Key we used in Phase 5 to store driver locations
    private static final String DRIVER_GEO_KEY = "driver_locations";
    private static final double SEARCH_RADIUS_KM = 5.0;
    public DriverServiceImpl(DriverRepository driverRepository, StringRedisTemplate stringRedisTemplate) {
        this.driverRepository = driverRepository;
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @Override
    @Transactional
    public DriverResponseDto registerDriver(UUID secureUserId,DriverRegistrationRequestDto driverRegistrationRequestDto) {
        if (driverRepository.existsByUserId(secureUserId)) {
            throw new IllegalDriverStateException("User is already registered as a driver.");
        }

        Driver driver = new Driver();
        driver.setUserId(secureUserId);
        driver.setVehiclePlate(driverRegistrationRequestDto.getVehiclePlate());
            Driver savedDriver= driverRepository.save(driver);
            return modelMapper.map(savedDriver, DriverResponseDto.class);
    }

    @Override
    public DriverResponseDto toggleAvailability(UUID driverId, AvailabilityStatus status) {
        Driver driver= driverRepository.findById(driverId)
                .orElseThrow(() -> new DriverNotFoundException("Driver not found"));
        if(driver.getAvailabilityStatus()==AvailabilityStatus.IN_RIDE)
        {
            throw new IllegalDriverStateException("Cannot change status while in a ride.");
        }
        driver.setAvailabilityStatus(status);
        Driver updatedDriver = driverRepository.save(driver);
        return modelMapper.map(updatedDriver, DriverResponseDto.class);
    }

    @Override
    public void findAndNotifyNearbyDrivers(UUID rideId, double pickupLat, double pickupLng) {
        System.out.println("🔍 Searching Redis for drivers within " + SEARCH_RADIUS_KM + "km of: " + pickupLat + ", " + pickupLng);

        // 1. The Golden Rule: Redis expects coordinates in (Longitude, Latitude) order!
        Point pickupLocation = new Point(pickupLng, pickupLat);

        // 2. Define the exact search area (5 Kilometers)
        Distance searchRadius = new Distance(SEARCH_RADIUS_KM, Metrics.KILOMETERS);
        Circle searchArea = new Circle(pickupLocation, searchRadius);

        // 3. Execute the lightning-fast GEORADIUS query
        GeoResults<RedisGeoCommands.GeoLocation<String>> nearbyDrivers =
                stringRedisTemplate.opsForGeo().radius(DRIVER_GEO_KEY, searchArea);

        // 4. Process the results
        if (nearbyDrivers == null || nearbyDrivers.getContent().isEmpty()) {
            System.out.println("⚠️ [Driver Service] No drivers found nearby for Ride ID: " + rideId);
            return;
        }

        System.out.println("✅ [Driver Service] Found " + nearbyDrivers.getContent().size() + " nearby drivers!");

        for (var result : nearbyDrivers.getContent()) {
            // Extract the driver's UUID from the Redis cache
            String driverIdStr = result.getContent().getName();

            // Phase 9/10 Preview: Instead of just printing, we will eventually push
            // a WebSocket or Kafka notification to this specific driver's mobile app!
            System.out.println("🚕 -> Dispatching ride request to Driver ID: " + driverIdStr);
        }
    }
}
