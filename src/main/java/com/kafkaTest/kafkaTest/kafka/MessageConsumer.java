package com.kafkaTest.kafkaTest.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

@Service
public class MessageConsumer {

    @KafkaListener(topics = "test-topic", groupId = "my-group")
    public void listen(String message) {
        System.out.println("Message reçu : " + message);
    }

    @PostConstruct
    public void init() {
        System.out.println("[MessageConsumer] initialized - listening on 'test-topic' with group 'my-group'");
    }
}
