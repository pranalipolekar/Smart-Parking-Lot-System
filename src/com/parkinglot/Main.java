package com.parkinglot;

import com.parkinglot.enums.*;
import com.parkinglot.models.*;

public class Main {
    public static void main(String[] args) {

        // 1. Create a floor
        ParkingFloor floor1 = new ParkingFloor(1);
        DisplayPanel panel1 = new DisplayPanel("DP-1");

        // 2. Add spots
        floor1.addParkingSpot(new ParkingSpot("S1", SpotType.SMALL));
        floor1.addParkingSpot(new ParkingSpot("S2", SpotType.SMALL));
        floor1.addParkingSpot(new ParkingSpot("M1", SpotType.MEDIUM));
        floor1.addParkingSpot(new ParkingSpot("L1", SpotType.LARGE));

        // 3. Update display panel initially
        panel1.update(floor1.getSpots());
        panel1.show();

        // 4. Create vehicles
        Vehicle v1 = new Vehicle("KA01AB1234", VehicleType.SMALL);
        Vehicle v2 = new Vehicle("KA02CD2222", VehicleType.MEDIUM);

        // 5. Park vehicles manually (Phase-1 — no strategy yet)
        System.out.println("\nParking vehicle v1 in S1...");
        floor1.getSpots().get(0).parkVehicle(v1);

        System.out.println("Parking vehicle v2 in M1...");
        floor1.getSpots().get(2).parkVehicle(v2);

        // 6. Update panel again
        panel1.update(floor1.getSpots());
        panel1.show();

        // 7. Unpark one vehicle
        System.out.println("\nUnparking vehicle from S1...");
        floor1.getSpots().get(0).unparkVehicle();

        // 8. Update panel again
        panel1.update(floor1.getSpots());
        panel1.show();
    }
}
