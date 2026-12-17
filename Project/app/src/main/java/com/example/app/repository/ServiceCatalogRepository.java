package com.example.app.repository;

import com.example.app.model.ServiceCatalog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceCatalogRepository extends JpaRepository<ServiceCatalog, Long> {
    boolean existsByServiceNameIgnoreCase(String serviceName);
}
