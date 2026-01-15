package com.rodavia.pss.service;

import com.rodavia.pss.entity.OrderEntity;
import com.rodavia.pss.payload.Order;
import com.rodavia.pss.repository.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderEntity saveOrder(Order order) {

        log.debug(
                "Persisting Order [id={}, customer={}] to database",
                order.getId(),
                order.getCustomerName()
        );

        OrderEntity entity = new OrderEntity();
        entity.setOrderId(order.getId());
        entity.setCustomerName(order.getCustomerName());
        entity.setProduct(order.getProduct());
        entity.setQuantity(order.getQuantity());

        OrderEntity saved = orderRepository.save(entity);

        log.info(
                "Order persisted successfully | dbId={}, orderId={}",
                saved.getId(),
                order.getId()
        );

        return saved;
    }

    public List<OrderEntity> getAllOrders() {
        log.debug("Fetching all orders from database");
        return orderRepository.findAll();
    }
}
