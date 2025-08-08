package com.example.Kafka_Demo.controller;
import com.example.Kafka_Demo.service.KafkaProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaProducer kafkaProducer;

    // Example: http://localhost:8080/kafka/publish?message=HelloKafkapostmen
    @PostMapping("/publish")
    public String sendMessage(@RequestParam("message") String message) {
        kafkaProducer.sendMessage(message);
        return "Message sent to Kafka!";
    }
}
