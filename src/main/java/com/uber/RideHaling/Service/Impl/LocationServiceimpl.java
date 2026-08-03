package com.uber.RideHaling.Service.Impl;

import com.uber.RideHaling.PayLoad.RequestDTO.LocationPingDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.NearbyDriverResponseDto;
import com.uber.RideHaling.Service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class LocationServiceimpl implements LocationService {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    private static final String DRIVER_GEO_KEY = "driver_locations";
    @Override
    public void updateDriverLocation(UUID driverId, LocationPingDto pingDto) {
        Point driverLocation = new Point(pingDto.getLongitude(), pingDto.getLatitude());
        stringRedisTemplate.opsForGeo().add(DRIVER_GEO_KEY,driverLocation,driverId.toString());
    }

    @Override
    public List<NearbyDriverResponseDto> getNearbyDrivers(double latitude, double longitude, double radiusInKm) {

        Point riderLocation= new Point(longitude,latitude);
        Distance searchRadius = new Distance(radiusInKm, Metrics.KILOMETERS);
        Circle circle = new Circle(riderLocation, searchRadius);

        RedisGeoCommands.GeoRadiusCommandArgs args = RedisGeoCommands.GeoRadiusCommandArgs.newGeoRadiusArgs()
                .includeCoordinates()
                .includeDistance()
                .sortAscending();

        GeoResults<RedisGeoCommands.GeoLocation<String>> results =
                stringRedisTemplate.opsForGeo().radius(DRIVER_GEO_KEY, circle, args);
        List<NearbyDriverResponseDto> nearByDrivers=new ArrayList();
        if(results !=null){
            results.forEach(result->{
                UUID driverId = UUID.fromString(result.getContent().getName());
                Point driverPoint = result.getContent().getPoint();
                double distance = result.getDistance().getValue();
                nearByDrivers.add(new NearbyDriverResponseDto(
                        driverId,
                        driverPoint.getY(), // Latitude
                        driverPoint.getX(), // Longitude
                        distance
                ));
            });

        }
        return nearByDrivers;
    }
}


