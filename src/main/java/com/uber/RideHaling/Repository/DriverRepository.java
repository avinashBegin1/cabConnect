package com.uber.RideHaling.Repository;

import com.uber.RideHaling.Model.Driver;
import com.uber.RideHaling.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface DriverRepository extends JpaRepository<Driver, UUID> {
    /**
     * Checks if a driver profile already exists for a given User ID.
     * This is crucial because we enforce the relationship between the
     * User Service and Driver Service logically at the application level,
     * rather than using a database Foreign Key.
     *
     * @param userId The UUID from the User Service
     * @return true if a driver profile exists for this user, false otherwise
     */
    boolean existsByUserId(UUID userId);
}
