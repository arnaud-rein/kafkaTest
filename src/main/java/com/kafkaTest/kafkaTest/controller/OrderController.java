package com.kafkaTest.kafkaTest.controller;

import com.kafkaTest.kafkaTest.kafka.OrderProducer;
import com.kafkaTest.kafkaTest.model.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody Order order) {
        if (order.getOrderId() == null || order.getOrderId().isEmpty()) {
            order.setOrderId(UUID.randomUUID().toString());
        }
        orderProducer.sendOrder(order);
        return ResponseEntity.ok("Order envoyé: " + order.getOrderId());
    }

    // Simple GET to create a sample order quickly from browser
    @GetMapping("/sample")
    public ResponseEntity<String> sampleOrder() {
        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setCustomer("Alice");
        order.setItems("Pizza x1, Soda x1");
        order.setAddress("123 Rue Principale");
        order.setPrice(19.99);
        orderProducer.sendOrder(order);
        return ResponseEntity.ok("Sample order envoyé: " + order.getOrderId());
    }
}
