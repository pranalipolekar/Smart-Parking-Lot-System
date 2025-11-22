package com.parkinglot;

import com.parkinglot.models.ParkingFloor;
import com.parkinglot.models.Vehicle;
import com.parkinglot.parkingticket.ParkingTicket;
import com.parkinglot.panel.EntryPanel;
import com.parkinglot.panel.ExitPanel;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private final String name;
    private List<ParkingFloor> floors = new ArrayList<>();
    private EntryPanel entryPanel;
    private ExitPanel exitPanel;

    public ParkingLot(String name, EntryPanel entryPanel) {
        this.name = name;
        this.entryPanel = entryPanel;
    }

    public ParkingLot(String mySmartParkingLot) {
        this.name = mySmartParkingLot;
    }

    // Floors management
    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public void removeFloor(ParkingFloor floor) {
        floors.remove(floor);
    }

    public List<ParkingFloor> getFloors() {
        return new ArrayList<>(floors);
    }

    // EntryPanel getter/setter
    public EntryPanel getEntryPanel() {
        return entryPanel;
    }

    public void setEntryPanel(EntryPanel entryPanel) {
        this.entryPanel = entryPanel;
    }

    // ExitPanel getter/setter
    public ExitPanel getExitPanel() {
        return exitPanel;
    }

    public void setExitPanel(ExitPanel exitPanel) {
        this.exitPanel = exitPanel;
    }

    // Park a vehicle using EntryPanel; returns ParkingTicket
    public ParkingTicket parkVehicle(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            try {
                ParkingTicket ticket = entryPanel.parkVehicle(floor, vehicle);
                return ticket; // parked successfully
            } catch (IllegalStateException e) {
                // Current floor full, try next floor
            }
        }
        throw new IllegalStateException(
                "Parking Lot Full! No available spot for vehicle: " + vehicle.getVehicleNumber());
    }

    // Unpark a vehicle using ExitPanel
    public void unparkVehicle(ParkingTicket ticket) {
        if (exitPanel == null) {
            throw new IllegalStateException("ExitPanel is not configured!");
        }
       // exitPanel.unparkVehicle(ticket);
    }
}
