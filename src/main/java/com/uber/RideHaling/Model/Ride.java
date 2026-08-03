package com.uber.RideHaling.Model;

import com.uber.RideHaling.Model.Enum.RideStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
@Entity
@Table(name = "rides")
@Data
@NoArgsConstructor
public class Ride {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // Unique identifier for the ride [cite: 12]

    // We do not use foreign keys to link to the db_users or db_driver tables[cite: 10].
    @Column(nullable = false)
    private UUID riderId;

    @Column(nullable = true)
    private UUID driverId; // Assigned only when a driver accepts [cite: 13]

    @Column(nullable = false)
    private Double pickupLat; // Starting latitude [cite: 14]

    @Column(nullable = false)
    private Double pickupLng; // Starting longitude [cite: 14]

    @Column(nullable = false)
    private Double dropoffLat;

    @Column(nullable = false)
    private Double dropoffLng;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RideStatus status; // REQUESTED, ACCEPTED, IN_PROGRESS, etc. [cite: 15]

    // The crucial addition for solving the race condition
    @Version
    private Long version; // We add a @Version field to our Ride entity.
}
