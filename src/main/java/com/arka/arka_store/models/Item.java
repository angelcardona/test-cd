package com.arka.arka_store.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor

@Getter
@Setter
public class Item {
    private Long id;
    private String productSku;
    private Double price;
    private Integer  quantity;

    public Item(String productSku, Integer quantity) {
        this.productSku = productSku;
        this.quantity = quantity;
    }

    public Double calculateTotal(){
        return this.price*quantity;
    }
}
