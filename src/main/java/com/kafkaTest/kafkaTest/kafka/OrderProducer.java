package com.kafkaTest.kafkaTest.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kafkaTest.kafkaTest.model.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendOrder(Order order) {
        try {
            String payload = objectMapper.writeValueAsString(order);
            kafkaTemplate.send("order-created", order.getOrderId(), payload);
            System.out.println("[OrderProducer] sent order key=" + order.getOrderId() + " payload=" + payload);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
