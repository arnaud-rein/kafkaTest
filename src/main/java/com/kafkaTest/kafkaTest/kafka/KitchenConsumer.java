package com.kafkaTest.kafkaTest.kafka;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

@Service
public class KitchenConsumer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public KitchenConsumer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "order-created", groupId = "kitchen-group")
    public void prepareOrder(ConsumerRecord<String, String> record) {
        String key = record.key();
        String message = record.value();
        long offset = record.offset();
        System.out.println(String.format("[KitchenConsumer] received key=%s offset=%d value=%s", key, offset, message));

        // Simule la préparation
        // On peut ajouter des conditions pour simuler la préparation
        kafkaTemplate.send("order-prepared", key, message + " (préparée)");
    }

    @PostConstruct
    public void init() {
        System.out.println("[KitchenConsumer] initialized - listening on 'order-created' with group 'kitchen-group'");
    }
}
