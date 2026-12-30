package com.example.orders;

public interface PaymentGateway {
    void charge(String paymentToken, int quantity);
}
