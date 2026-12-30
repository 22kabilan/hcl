package com.example.orders;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    private final OrderProcessor processor;

    public OrderController(OrderProcessor processor) {
        this.processor = processor;
    }

    @PostMapping("/orders")
    public ResponseEntity<String> create(@RequestBody OrderRequest request) {
        OrderResult result = processor.process(request);
        return ResponseEntity.status(result.status()).body(result.message());
    }
}
