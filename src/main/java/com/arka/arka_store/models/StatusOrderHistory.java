package com.arka.arka_store.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
public class StatusOrderHistory {
    private  Long id;
    private UUID orderId;
    private LocalDateTime createAt=LocalDateTime.now();
    private LocalDateTime updateAt;
    private OrderStatus lastStatus;
    private OrderStatus newStatus;

    public StatusOrderHistory(OrderStatus newStatus, OrderStatus lastStatus, UUID orderId) {
        this.newStatus = newStatus;
        this.lastStatus = lastStatus;
        this.orderId = orderId;
    }
}
