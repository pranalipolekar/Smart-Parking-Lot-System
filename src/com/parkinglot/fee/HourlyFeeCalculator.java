package com.parkinglot.fee;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.parkingticket.ParkingTicket;
import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyFeeCalculator implements FeeCalculator {

    private final double smallRatePerHour;
    private final double mediumRatePerHour;
    private final double largeRatePerHour;

    public HourlyFeeCalculator(double smallRate, double mediumRate, double largeRate) {
        this.smallRatePerHour = smallRate;
        this.mediumRatePerHour = mediumRate;
        this.largeRatePerHour = largeRate;
    }

    @Override
    public double calculate(ParkingTicket ticket) {
        LocalDateTime entryTime = ticket.getEntryTime();
        LocalDateTime exitTime = ticket.getExitTime();

        if (exitTime == null) {
            exitTime = LocalDateTime.now(); // fallback if not set
        }

        long minutes = Duration.between(entryTime, exitTime).toMinutes();
        double hours = Math.ceil(minutes / 60.0); // round up to next hour

        VehicleType type = ticket.getVehicle().getVehicleType();
        double rate;

        switch (type) {
            case SMALL -> rate = smallRatePerHour;
            case MEDIUM -> rate = mediumRatePerHour;
            case LARGE -> rate = largeRatePerHour;
            default -> rate = smallRatePerHour;
        }

        return hours * rate;
    }
}
