package com.example.app.controller;

import com.example.app.dto.CreateOrderRequest;
import com.example.app.dto.OrderResponse;
import com.example.app.model.OrderStatus;
import com.example.app.service.LaundryOrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class LaundryOrderController {

    private final LaundryOrderService orderService;

    public LaundryOrderController(LaundryOrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderResponse createOrder(@RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping
    public Page<OrderResponse> getAllOrders(@PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {
        return orderService.getAllOrders(pageable);
    }

    @GetMapping("/status/{status}")
    public Page<OrderResponse> getOrdersByStatus(
        @PathVariable OrderStatus status,
        @PageableDefault(size = 10, sort = "createdAt") Pageable pageable
    ) {
        return orderService.getOrdersByStatus(status, pageable);
    }

    @GetMapping("/{id}")
    public OrderResponse getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PatchMapping("/{id}/status")
    public OrderResponse updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return orderService.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }
}
