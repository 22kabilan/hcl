package com.example.app.controller;

import com.example.app.dto.ServiceCatalogRequest;
import com.example.app.dto.ServiceCatalogResponse;
import com.example.app.service.ServiceCatalogService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceCatalogController {

    private final ServiceCatalogService catalogService;

    public ServiceCatalogController(ServiceCatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @PostMapping
    public ServiceCatalogResponse createService(@RequestBody ServiceCatalogRequest request) {
        return catalogService.createService(request);
    }

    @GetMapping
    public List<ServiceCatalogResponse> getAllServices() {
        return catalogService.getAllServices();
    }
}
