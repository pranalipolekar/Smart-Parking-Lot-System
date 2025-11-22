package com.parkinglot.panel;

import com.parkinglot.models.ParkingFloor;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;
import com.parkinglot.parkingticket.ParkingTicket;
import com.parkinglot.parkingticket.ParkingTicketGenerator;
import com.parkinglot.strategy.AllocationStrategy;

public class EntryPanel {

    private final String panelId;
    private final AllocationStrategy allocationStrategy;
    private final ParkingTicketGenerator ParkingTicketGenerator;

    public EntryPanel(String panelId, AllocationStrategy allocationStrategy, ParkingTicketGenerator ticketGenerator) {
        this.panelId = panelId;
        this.allocationStrategy = allocationStrategy;
        this.ParkingTicketGenerator = ticketGenerator;
    }

    /**
     * Parks the vehicle on the given floor using the allocation strategy
     * and generates a parking ticket.
     */
    public ParkingTicket parkVehicle(ParkingFloor floor, Vehicle vehicle) {
        // Get next available spot according to strategy
        var optionalSpot = allocationStrategy.getNextAvailableSpot(floor, vehicle);
        if (optionalSpot.isEmpty()) {
            throw new IllegalStateException("No available spot for vehicle: " + vehicle.getVehicleNumber());
        }

        ParkingSpot spot = optionalSpot.get();

        // Park vehicle in the spot (updates display panel)
        floor.parkVehicleAtSpot(spot, vehicle);

        // Generate ticket
        ParkingTicket ticket = ParkingTicketGenerator.generateTicket(vehicle, spot);

        // Print ticket
        ParkingTicketGenerator.printTicket(ticket);

        return ticket;
    }
}
