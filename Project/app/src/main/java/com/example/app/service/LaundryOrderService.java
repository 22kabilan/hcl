package com.example.app.service;

import com.example.app.dto.CreateOrderRequest;
import com.example.app.dto.OrderItemRequest;
import com.example.app.dto.OrderItemResponse;
import com.example.app.dto.OrderResponse;
import com.example.app.model.*;
import com.example.app.repository.CustomerRepository;
import com.example.app.repository.LaundryOrderRepository;
import com.example.app.repository.ServiceCatalogRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LaundryOrderService {

    private final LaundryOrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ServiceCatalogRepository catalogRepository;

    public LaundryOrderService(
        LaundryOrderRepository orderRepository,
        CustomerRepository customerRepository,
        ServiceCatalogRepository catalogRepository
    ) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.catalogRepository = catalogRepository;
    }

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
            .orElseThrow(() -> new RuntimeException("Customer not found: " + request.customerId()));

        LaundryOrder order = new LaundryOrder(customer);

        for (OrderItemRequest itemReq : request.items()) {
            ServiceCatalog service = catalogRepository.findById(itemReq.serviceId())
                .orElseThrow(() -> new RuntimeException("Service not found: " + itemReq.serviceId()));
            order.addItem(new OrderItem(service, itemReq.quantity()));
        }

        LaundryOrder saved = orderRepository.save(order);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<OrderResponse> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<OrderResponse> getOrdersByStatus(OrderStatus status, Pageable pageable) {
        return orderRepository.findByStatus(status, pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long id) {
        LaundryOrder order = orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found: " + id));
        return toResponse(order);
    }

    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus status) {
        LaundryOrder order = orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found: " + id));
        order.setStatus(status);
        return toResponse(orderRepository.save(order));
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    private OrderResponse toResponse(LaundryOrder order) {
        List<OrderItemResponse> itemResponses = order.getItems()
            .stream()
            .map(item -> new OrderItemResponse(
                item.getService().getId(),
                item.getService().getServiceName(),
                item.getQuantity(),
                item.getUnitPriceSnapshot(),
                item.getSubtotal()
            ))
            .toList();

        return new OrderResponse(
            order.getId(),
            order.getCustomer().getId(),
            order.getCustomer().getName(),
            order.getStatus(),
            order.getTotalAmount(),
            order.getCreatedAt(),
            itemResponses
        );
    }
}
