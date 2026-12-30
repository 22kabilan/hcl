package com.example.orders;

public record OrderRequest(String customerEmail, Integer quantity, String paymentToken) {
    /** The default record toString() would print the email and token. */
    @Override
    public String toString() {
        return "OrderRequest[quantity=" + quantity + "]";
    }
}
