package com.example.orders;

/** Stand-in for a real provider. Quantity 99 simulates an outage. */
public class SimulatedPaymentGateway implements PaymentGateway {
    @Override
    public void charge(String paymentToken, int quantity) {
        if (quantity == 99) {
            throw new IllegalStateException("Payment provider timed out");
        }
    }
}
