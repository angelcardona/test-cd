package com.arka.arka_store.resources.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PurchaseItemRequest {
    private String productSKU;
    private Integer quantity;
}
