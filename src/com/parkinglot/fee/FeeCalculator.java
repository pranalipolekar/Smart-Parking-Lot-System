package com.parkinglot.fee;

import com.parkinglot.parkingticket.ParkingTicket;

public interface FeeCalculator {
    double calculate(ParkingTicket ticket);
}

