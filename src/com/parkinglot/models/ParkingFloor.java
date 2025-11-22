package com.parkinglot.models;

import java.util.ArrayList;
import java.util.List;
public class ParkingFloor {
    private final int floorNumber;
    private List<ParkingSpot> spots ;
    private DisplayPanel displayPanel;

    public ParkingFloor(int floorNumber,String panelId) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>();
        this.displayPanel = new DisplayPanel(panelId);
    }

    public ParkingFloor(int floorNumber, List<ParkingSpot> spots, String panelId) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>(spots);
        this.displayPanel = new DisplayPanel(panelId);
    }
    public int getFloorNumber() {
        return floorNumber;
    }
    public List<ParkingSpot> getSpots() {
        return new ArrayList<>(spots);
    }

    public DisplayPanel getDisplayPanel() {
        return displayPanel;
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

    public void parkVehicleAtSpot(ParkingSpot spot, Vehicle vehicle) {
        if (!spots.contains(spot))
            throw new IllegalArgumentException("Spot does not belong to this floor");
        spot.parkVehicle(vehicle);
        displayPanel.update(spots); // floor updates the panel
    }

    public void unparkVehicleAtSpot(ParkingSpot spot) {
        spot.unparkVehicle();
        displayPanel.update(spots); // floor updates the panel
    }

}
