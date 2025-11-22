package com.parkinglot.models;

import java.util.ArrayList;
import java.util.List;
public class ParkingFloor {
    private final int floorNumber;
    private List<ParkingSpot> spots ;

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>();
    }


    public ParkingFloor(int floorNumber, List<ParkingSpot> spots) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>(spots);
    }
    public int getFloorNumber() {
        return floorNumber;
    }
    public List<ParkingSpot> getSpots() {
        return new ArrayList<>(spots);
    }


    public void addParkingSpot(ParkingSpot spot){
        this.spots.add(spot);
    }
    public void removeParkingSpot(ParkingSpot spot){
        this.spots.remove(spot);
    }
    public List<ParkingSpot>getAvailableSpots(){
        List<ParkingSpot> availableSpots = new ArrayList<>();
        for(ParkingSpot spot: spots){
            if(!spot.isOccupied()){
                availableSpots.add(spot);
            }
        }
        return availableSpots;
    }

}
