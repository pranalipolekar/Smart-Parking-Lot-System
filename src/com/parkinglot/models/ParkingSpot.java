package com.parkinglot.models;

import com.parkinglot.enums.SpotType;

public class ParkingSpot {
    private String spotId;
    private SpotType spotType;
    private Vehicle parkdeVehicle;
    private boolean isOccupied=false;

    public ParkingSpot(String spotId,SpotType spotType){
        this.spotId = spotId;
        this.spotType = spotType;
        this.isOccupied = false;
        this.parkdeVehicle = null;
    }

    public String getSpotId() {
        return spotId;
    }

    public Vehicle getParkdeVehicle() {
        return parkdeVehicle;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void parkVehicle(Vehicle vehicle){
        if(isOccupied)
            throw new IllegalStateException("Parking Spot is already occupied");
        this.parkdeVehicle = vehicle;
        this.isOccupied = true;

    }

    public void unparkVehicle(){
        this.parkdeVehicle = null;
        this.isOccupied = false;
    }

}
