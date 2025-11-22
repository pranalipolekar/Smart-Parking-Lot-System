package com.parkinglot.parkingticket;

import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;

import java.time.LocalDateTime;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot spot, LocalDateTime entryTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = entryTime;
        this.exitTime = null;
    }
    public ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot spot, LocalDateTime entryTime, LocalDateTime exitTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getSpot() { return spot; }
    public LocalDateTime getEntryTime() { return entryTime; }

    public LocalDateTime getExitTime() { return exitTime; }

    public ParkingTicket setExitTime(LocalDateTime exitTime) {
         this.exitTime = exitTime;
         return this;
    }
    }


