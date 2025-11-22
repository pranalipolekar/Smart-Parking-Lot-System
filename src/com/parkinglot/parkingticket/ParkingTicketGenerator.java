package com.parkinglot.parkingticket;

import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;

import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingTicketGenerator {

    /**
     * Generates a new parking ticket for the given vehicle and parking spot.
     */
    public ParkingTicket generateTicket(Vehicle vehicle, ParkingSpot spot) {
        String ticketId = UUID.randomUUID().toString(); // unique ticket ID
        LocalDateTime entryTime = LocalDateTime.now();
        return new ParkingTicket(ticketId, vehicle, spot, entryTime);
    }

    /**
     * Prints the parking ticket details.
     */
    public void printTicket(ParkingTicket ticket) {
        System.out.println("===== PARKING TICKET =====");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Vehicle: " + ticket.getVehicle().getVehicleNumber() +
                " (" + ticket.getVehicle().getVehicleType() + ")");
        System.out.println("Spot: " + ticket.getSpot().getSpotId() +
                " [" + ticket.getSpot().getSpotType() + "]");
        System.out.println("Entry Time: " + ticket.getEntryTime());
        if(ticket.getExitTime() != null) {
            System.out.println("Exit Time: " + ticket.getExitTime());
        }
        System.out.println("==========================");
    }
}
