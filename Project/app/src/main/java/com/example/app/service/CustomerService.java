package com.example.app.service;

import com.example.app.dto.CustomerRequest;
import com.example.app.dto.CustomerResponse;
import com.example.app.model.Customer;
import com.example.app.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerResponse createCustomer(CustomerRequest request) {
        if (customerRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new IllegalArgumentException("Phone number already registered");
        }
        Customer saved = customerRepository.save(
            new Customer(request.name(), request.phoneNumber(), request.address())
        );
        return toResponse(saved);
    }

    public Page<CustomerResponse> getAllCustomers(Pageable pageable) {
        return customerRepository.findAll(pageable).map(this::toResponse);
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
            customer.getId(),
            customer.getName(),
            customer.getPhoneNumber(),
            customer.getAddress()
        );
    }
}
