package com.example.app.controller;

import com.example.app.dto.CustomerRequest;
import com.example.app.dto.CustomerResponse;
import com.example.app.service.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public CustomerResponse createCustomer(@RequestBody CustomerRequest request) {
        return customerService.createCustomer(request);
    }

    @GetMapping
    public Page<CustomerResponse> getAllCustomers(@PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return customerService.getAllCustomers(pageable);
    }
}
