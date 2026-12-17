package com.example.app.dto;

import java.math.BigDecimal;

public record ServiceCatalogRequest(String serviceName, BigDecimal unitPrice) {}
