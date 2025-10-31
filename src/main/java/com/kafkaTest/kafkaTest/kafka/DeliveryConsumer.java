package com.kafkaTest.kafkaTest.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

@Service
public class DeliveryConsumer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public DeliveryConsumer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "order-prepared", groupId = "delivery-group")
    public void deliverOrder(ConsumerRecord<String, String> record) {
        String key = record.key();
        String message = record.value();
        long offset = record.offset();
        System.out.println(String.format("[DeliveryConsumer] received key=%s offset=%d value=%s", key, offset, message));

        kafkaTemplate.send("order-delivered", key, message + " (livrée)");
    }

    @PostConstruct
    public void init() {
        System.out.println("[DeliveryConsumer] initialized - listening on 'order-prepared' with group 'delivery-group'");
    }
}
