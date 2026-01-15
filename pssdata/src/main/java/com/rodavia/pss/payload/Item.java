package com.rodavia.pss.payload;

import lombok.Data;

@Data
public class Item {
    int id;
    int productId;
    String itemName;
    int quantity;
    int price;
    String uom;
}
