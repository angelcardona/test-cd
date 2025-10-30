package com.arka.arka_store.models;

import jakarta.persistence.Enumerated;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class StockHistory {
    private Long id;
    private String productSKU;
    private Integer previousStock;
    private Integer newStock;
    @Enumerated
    private ReasonUpdateStock reason;
    private LocalDateTime changeAt;

    public StockHistory(String productSKU, Integer previousStock, Integer newStock) {
        this.productSKU = productSKU;
        this.previousStock = previousStock;
        this.newStock = newStock;
        this.changeAt = LocalDateTime.now();
    }
    public void assignReasonLikePurchase(){
        this.reason=ReasonUpdateStock.PURCHASES;
    }
}
