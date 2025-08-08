package com.example.Kafka_Demo.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaProducer {

    private static final String TOPIC = "test-topic";

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String message) {


        kafkaTemplate.send(TOPIC, message);
        System.out.println("Producer sent message: " + message);
        log.info("Producer sent message: {}", message);


    }
}
