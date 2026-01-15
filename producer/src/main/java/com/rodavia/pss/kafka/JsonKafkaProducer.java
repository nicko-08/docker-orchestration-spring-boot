package com.rodavia.pss.kafka;

import com.rodavia.pss.payload.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class JsonKafkaProducer {

    private static final String TOPIC = "pss_order";

    private final KafkaTemplate<String, Order> kafkaTemplate;

    public JsonKafkaProducer(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(Order order) {

        log.info(
                "Sending Order [id={}, customer={}] to Kafka topic [{}]",
                order.getId(),
                order.getCustomerName(),
                TOPIC
        );

        Message<Order> message = MessageBuilder
                .withPayload(order)
                .setHeader(KafkaHeaders.TOPIC, TOPIC)
                .build();

        kafkaTemplate.send(message)
                .addCallback(
                        result -> log.info(
                                "Order [id={}] published successfully | partition={}, offset={}",
                                order.getId(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset()
                        ),
                        ex -> log.error(
                                "Failed to publish Order [id={}] to Kafka topic [{}]",
                                order.getId(),
                                TOPIC,
                                ex
                        )
                );
    }
}
