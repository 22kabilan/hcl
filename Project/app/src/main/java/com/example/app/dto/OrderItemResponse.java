package com.example.app.dto;

import java.math.BigDecimal;

public record OrderItemResponse(
    Long serviceId,
    String serviceName,
    int quantity,
    BigDecimal unitPrice,
    BigDecimal subtotal
) {}
