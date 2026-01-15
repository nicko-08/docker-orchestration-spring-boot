package com.rodavia.pss.kafka;

import com.rodavia.pss.payload.Order;
import com.rodavia.pss.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class JsonKafkaConsumer {

    private final OrderService orderService;

    public JsonKafkaConsumer(OrderService orderService) {
        this.orderService = orderService;
    }

    @KafkaListener(topics = "pss_order", groupId = "myGroup")
    public void consume(Order order) {

        log.info(
                "Consumed Order [id={}, customer={}] from Kafka topic [pss_order]",
                order.getId(),
                order.getCustomerName()
        );

        orderService.saveOrder(order);
    }
}

