package com.rodavia.pss.kafka;

import com.rodavia.pss.payload.Order;
import com.rodavia.pss.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class JsonKafkaConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonKafkaConsumer.class);
    private final OrderService orderService;

    public JsonKafkaConsumer(OrderService orderService) {
        this.orderService = orderService;
    }

    @KafkaListener(topics = "pss_order", groupId = "myGroup")
    public void consume(Order order) {
        LOGGER.info("Json message received -> {}", order.toString());
        orderService.saveOrder(order);
    }
}
