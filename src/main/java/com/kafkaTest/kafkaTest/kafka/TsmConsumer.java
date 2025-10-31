package com.kafkaTest.kafkaTest.kafka;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

@Service
public class TsmConsumer {

    @PostConstruct
    public void init() {
        System.out.println("[TsmConsumer] initialized - listening to topics matching 'order-.*' (group: tsm-group)");
    }


    @KafkaListener(topicPattern = "order-.*", groupId = "tsm-group")
    public void handle(ConsumerRecord<String, String> record) {
        String topic = record.topic();
        String key = record.key();
        String value = record.value();
        int partition = record.partition();
        long offset = record.offset();

        System.out.printf(
                "[TsmConsumer] topic=%s partition=%d offset=%d key=%s value=%s\n",
                topic, partition, offset, key, value
        );
    }
}



    

