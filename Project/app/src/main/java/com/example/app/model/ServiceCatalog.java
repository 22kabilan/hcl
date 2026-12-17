package com.example.app.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(
    name = "service_catalog",
    indexes = {
        @Index(name = "idx_service_name", columnList = "service_name")
    }
)
public class ServiceCatalog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "service_name", nullable = false, unique = true, length = 60)
    private String serviceName;

    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    public ServiceCatalog() {}

    public ServiceCatalog(String serviceName, BigDecimal unitPrice) {
        this.serviceName = serviceName;
        this.unitPrice = unitPrice;
    }

    public Long getId() { return id; }
    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
}
