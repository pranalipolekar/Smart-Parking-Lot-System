package com.parkinglot.payment;

public class CashPaymentProcessor implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        System.out.println("Received cash payment of amount: Rs." + amount);
    }
}
