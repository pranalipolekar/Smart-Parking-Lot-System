package com.parkinglot.panel;

import com.parkinglot.fee.FeeCalculator;
import com.parkinglot.parkingticket.ParkingTicket;
import com.parkinglot.payment.PaymentProcessor;

import java.time.LocalDateTime;

public class ExitPanel {

    private String panelId;
    private FeeCalculator feeCalculator;
    private PaymentProcessor paymentProcessor;

    public ExitPanel(String panelId, FeeCalculator feeCalculator, PaymentProcessor paymentProcessor) {
        this.panelId = panelId;
        this.feeCalculator = feeCalculator;
        this.paymentProcessor = paymentProcessor;
    }

    public void processExit(ParkingTicket ticket) {
        // Only set exit time if not already set
        if (ticket.getExitTime() == null) {
            ticket.setExitTime(LocalDateTime.now());
        }
        // 2. Calculate fee
        double fee = feeCalculator.calculate(ticket);

        // 3. Process payment
        paymentProcessor.pay(fee);

        // 4. Free parking spot
        ticket.getSpot().unparkVehicle();

        System.out.println("Vehicle " + ticket.getVehicle().getVehicleNumber() + " exited. Fee: " + fee);
    }
}
