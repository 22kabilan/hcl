package com.example.app.dto;

import java.math.BigDecimal;

public record ServiceCatalogResponse(Long id, String serviceName, BigDecimal unitPrice) {}
