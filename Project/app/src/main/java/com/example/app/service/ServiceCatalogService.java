package com.example.app.service;

import com.example.app.dto.ServiceCatalogRequest;
import com.example.app.dto.ServiceCatalogResponse;
import com.example.app.model.ServiceCatalog;
import com.example.app.repository.ServiceCatalogRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceCatalogService {

    private final ServiceCatalogRepository catalogRepository;

    public ServiceCatalogService(ServiceCatalogRepository catalogRepository) {
        this.catalogRepository = catalogRepository;
    }

    public ServiceCatalogResponse createService(ServiceCatalogRequest request) {
        if (catalogRepository.existsByServiceNameIgnoreCase(request.serviceName())) {
            throw new IllegalArgumentException("Service already exists");
        }
        ServiceCatalog saved = catalogRepository.save(
            new ServiceCatalog(request.serviceName(), request.unitPrice())
        );
        return new ServiceCatalogResponse(saved.getId(), saved.getServiceName(), saved.getUnitPrice());
    }

    public List<ServiceCatalogResponse> getAllServices() {
        return catalogRepository.findAll()
            .stream()
            .map(s -> new ServiceCatalogResponse(s.getId(), s.getServiceName(), s.getUnitPrice()))
            .toList();
    }
}
