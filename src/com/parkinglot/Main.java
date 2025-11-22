package com.parkinglot;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.fee.FeeCalculator;
import com.parkinglot.fee.HourlyFeeCalculator;
import com.parkinglot.models.ParkingFloor;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;
import com.parkinglot.panel.EntryPanel;
import com.parkinglot.panel.ExitPanel;
import com.parkinglot.parkingticket.ParkingTicket;
import com.parkinglot.parkingticket.ParkingTicketGenerator;
import com.parkinglot.payment.CashPaymentProcessor;
import com.parkinglot.payment.PaymentProcessor;
import com.parkinglot.strategy.FirstFitAllocationStrategy;

import java.time.LocalDateTime;


public class Main {
    public static void main(String[] args) {

        ParkingLot parkingLot = new ParkingLot("My Smart Parking Lot");

        // 1. Create a floor
        ParkingFloor floor1 = new ParkingFloor(1, "DP-1");
        ParkingFloor floor2 = new ParkingFloor(2, "DP-2");

        // Add floors to parking lot
        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        // Add spots to floors
        floor1.addParkingSpot(new ParkingSpot("S1", SpotType.SMALL));
        floor1.addParkingSpot(new ParkingSpot("S2", SpotType.SMALL));
        floor1.addParkingSpot(new ParkingSpot("M1", SpotType.MEDIUM));
        floor1.addParkingSpot(new ParkingSpot("L1", SpotType.LARGE));

        floor2.addParkingSpot(new ParkingSpot("S3", SpotType.SMALL));
        floor2.addParkingSpot(new ParkingSpot("M2", SpotType.MEDIUM));


        // Create allocation strategy and ticket generator
        FirstFitAllocationStrategy allocationStrategy = new FirstFitAllocationStrategy();
        ParkingTicketGenerator ticketGenerator = new ParkingTicketGenerator();

        // Create EntryPanel and attach it to the ParkingLot
        EntryPanel entryPanel = new EntryPanel("EP-1", allocationStrategy, ticketGenerator);
        parkingLot.setEntryPanel(entryPanel);

       // Create ExitPanel with fee calculator and payment processor
        FeeCalculator feeCalculator = new HourlyFeeCalculator(10, 20, 30); // $10/hr, $20/hr, $30/hr
        PaymentProcessor paymentProcessor = new CashPaymentProcessor();
        ExitPanel exitPanel = new ExitPanel("XP-1", feeCalculator, paymentProcessor);
        parkingLot.setExitPanel(exitPanel);

        // Create vehicles
        Vehicle v1 = new Vehicle("KA01AB1234", VehicleType.SMALL);
        Vehicle v2 = new Vehicle("KA02CD2222", VehicleType.MEDIUM);
        Vehicle v3 = new Vehicle("KA03EF5678", VehicleType.LARGE);

        // Park vehicles through EntryPanel
        System.out.println("\nParking v1...");
        ParkingTicket ticket1 = entryPanel.parkVehicle(floor1, v1); // uses allocation strategy internally

        System.out.println("Parking v2...");
        ParkingTicket ticket2 = entryPanel.parkVehicle(floor1, v2);

        System.out.println("Parking v3...");
        ParkingTicket ticket3 = entryPanel.parkVehicle(floor1, v3);

        // Show updated display panels
        System.out.println("\nFloor 1 Display Panel:");
        floor1.getDisplayPanel().show();

        System.out.println("\nFloor 2 Display Panel:");
        floor2.getDisplayPanel().show();

        //  Simulate vehicle exit


        System.out.println("\nVehicle v1 exiting...");
        ticket1.setExitTime(LocalDateTime.now().plusHours(2));
        exitPanel.processExit(ticket1);
        System.out.println("\nVehicle v2 exiting...");

        ticket2.setExitTime(LocalDateTime.now().plusHours(3));
        exitPanel.processExit(ticket2);
        ticketGenerator.printTicket(ticket2);
        ticketGenerator.printTicket(ticket1);

        // Show updated display panels after exit
        System.out.println("\nFloor 1 Display Panel after exits:");
        floor1.getDisplayPanel().show();
    }



        //
//        // 1. Create a floor
//        ParkingFloor floor1 = new ParkingFloor(1,"P1");
//        DisplayPanel panel1 = new DisplayPanel("DP-1");
//
//        // 2. Add spots
//        floor1.addParkingSpot(new ParkingSpot("S1", SpotType.SMALL));
//        floor1.addParkingSpot(new ParkingSpot("S2", SpotType.SMALL));
//        floor1.addParkingSpot(new ParkingSpot("M1", SpotType.MEDIUM));
//        floor1.addParkingSpot(new ParkingSpot("L1", SpotType.LARGE));
//
//        // 3. Update display panel initially
//        panel1.update(floor1.getSpots());
//        panel1.show();
//
//        // 4. Create vehicles
//        Vehicle v1 = new Vehicle("KA01AB1234", VehicleType.SMALL);
//        Vehicle v2 = new Vehicle("KA02CD2222", VehicleType.MEDIUM);
//
//        // 5. Park vehicles manually (Phase-1 — no strategy yet)
//        System.out.println("\nParking vehicle v1 in S1...");
//        floor1.getSpots().get(0).parkVehicle(v1);
//
//        System.out.println("Parking vehicle v2 in M1...");
//        floor1.getSpots().get(2).parkVehicle(v2);
//
//        // 6. Update panel again
//        panel1.update(floor1.getSpots());
//        panel1.show();
//
//        // 7. Unpark one vehicle
//        System.out.println("\nUnparking vehicle from S1...");
//        floor1.getSpots().get(0).unparkVehicle();
//
//        // 8. Update panel again
//        panel1.update(floor1.getSpots());
//        panel1.show();
    }
