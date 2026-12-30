package com.example.orders;

import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OrderProcessor {
    private static final Logger log = LoggerFactory.getLogger(OrderProcessor.class);
    private final PaymentGateway gateway;

    public OrderProcessor(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public OrderResult process(OrderRequest request) {
        String problem = validate(request);
        if (problem != null) {
            // WARN: the client sent bad input; the application itself is healthy.
            log.warn("Order validation failed reason={}", problem);
            return new OrderResult(400, problem);
        }
        String orderId = UUID.randomUUID().toString().substring(0, 8);
        log.debug("Charging order orderId={} quantity={}", orderId, request.quantity());
        try {
            gateway.charge(request.paymentToken(), request.quantity());
        } catch (RuntimeException e) {
            // ERROR: we could not serve a valid request. Passing e keeps the stack trace.
            log.error("Order failed: payment service unavailable orderId={}", orderId, e);
            return new OrderResult(503, "Payment service unavailable, try again later");
        }
        log.info("Order created orderId={} quantity={}", orderId, request.quantity());
        return new OrderResult(201, orderId);
    }

    private String validate(OrderRequest r) {
        if (r.customerEmail() == null || !r.customerEmail().contains("@")) return "invalid_email";
        if (r.quantity() == null || r.quantity() < 1 || r.quantity() > 100) return "invalid_quantity";
        if (r.paymentToken() == null || r.paymentToken().isBlank()) return "missing_payment_token";
        return null;
    }
}
