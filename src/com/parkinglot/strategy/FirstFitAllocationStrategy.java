package com.parkinglot.strategy;

import com.parkinglot.models.ParkingFloor;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;

import java.util.Optional;

public class FirstFitAllocationStrategy implements AllocationStrategy {

    @Override
    public Optional<ParkingSpot> getNextAvailableSpot(ParkingFloor floor, Vehicle vehicle) {
        for (ParkingSpot spot : floor.getAvailableSpots()) {
            if (canFitVehicle(spot, vehicle)) {
                return Optional.of(spot);
            }
        }
        // Instead of returning null, return empty Optional
        return Optional.empty();
    }
}
