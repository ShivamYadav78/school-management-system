package com.management.School.management.system.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "student-topic", groupId = "school-group")
    public void listen(String message) {
        System.out.println(" Received message from Kafka: " + message);
    }
}