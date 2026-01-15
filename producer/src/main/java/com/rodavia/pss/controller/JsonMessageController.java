package com.rodavia.pss.controller;

import com.rodavia.pss.kafka.JsonKafkaProducer;
import com.rodavia.pss.payload.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kafka")
@Slf4j
public class JsonMessageController {

    private final JsonKafkaProducer kafkaProducer;

    public JsonMessageController(JsonKafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publish(@RequestBody Order order) {

        log.info(
                "Received request to publish Order [id={}, customer={}] to Kafka",
                order.getId(),
                order.getCustomerName()
        );

        kafkaProducer.sendMessage(order);

        return ResponseEntity.ok("Order message successfully sent to Kafka topic");
    }
}
