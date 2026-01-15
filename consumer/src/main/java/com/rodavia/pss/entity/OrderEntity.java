package com.rodavia.pss.entity;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer orderId;
    private String customerName;
    private String product;
    private Integer quantity;
}
