package com.rodavia.pss.service;

import com.rodavia.pss.entity.OrderEntity;
import com.rodavia.pss.payload.Order;
import com.rodavia.pss.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {
    private static final Logger LOGGER = LoggerFactory.getLogger(OrderService.class);
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderEntity saveOrder(Order order) {
        OrderEntity entity = new OrderEntity();
        entity.setOrderId(order.getId());
        entity.setCustomerName(order.getCustomerName());
        entity.setProduct(order.getProduct());
        entity.setQuantity(order.getQuantity());

        OrderEntity saved = orderRepository.save(entity);
        LOGGER.info("Order saved to database with ID: {}", saved.getId());
        return saved;
    }

    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }
}
