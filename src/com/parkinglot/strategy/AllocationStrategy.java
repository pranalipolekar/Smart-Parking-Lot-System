package com.parkinglot.strategy;

import com.parkinglot.models.ParkingFloor;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;
import java.util.Optional;

public interface AllocationStrategy {

    /**
     * Finds the next available parking spot for the given vehicle.
     * Returns Optional.empty() if no spot is available.
     */
    Optional<ParkingSpot> getNextAvailableSpot(ParkingFloor floor, Vehicle vehicle);

    /**
     * Helper method to check if a vehicle can fit in a given spot.
     * Default method so implementations can reuse it.
     */
    default boolean canFitVehicle(ParkingSpot spot, Vehicle vehicle) {
        // Assume ordinal ordering SMALL < MEDIUM < LARGE
        return spot.getSpotType().ordinal() >= vehicle.getVehicleType().ordinal();
    }
}
