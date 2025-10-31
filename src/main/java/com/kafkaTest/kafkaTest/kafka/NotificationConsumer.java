package com.kafkaTest.kafkaTest.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import jakarta.annotation.PostConstruct;

@Service
public class NotificationConsumer {

    @KafkaListener(topics = "order-delivered", groupId = "notification-group")
    public void notifyClient(ConsumerRecord<String, String> record) {
        String key = record.key();
        String message = record.value();
        long offset = record.offset();
        System.out.println(String.format("[NotificationConsumer] received key=%s offset=%d value=%s", key, offset, message));
    }

    @PostConstruct
    public void init() {
        System.out.println("[NotificationConsumer] initialized - listening on 'order-delivered' with group 'notification-group'");
    }
}
