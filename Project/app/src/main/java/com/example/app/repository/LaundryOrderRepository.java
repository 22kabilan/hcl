package com.example.app.repository;

import com.example.app.model.LaundryOrder;
import com.example.app.model.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaundryOrderRepository extends JpaRepository<LaundryOrder, Long> {
    Page<LaundryOrder> findByStatus(OrderStatus status, Pageable pageable);
    Page<LaundryOrder> findByCustomerId(Long customerId, Pageable pageable);
}
