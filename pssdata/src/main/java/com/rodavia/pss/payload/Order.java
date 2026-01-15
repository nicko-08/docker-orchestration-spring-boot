package com.rodavia.pss.payload;

import lombok.Data;
@Data
public class Order {

    int id;
    String customerName;
    private String product;
    private int quantity;
}