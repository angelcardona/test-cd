package com.arka.arka_store.resources.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseItemResponse {
    private String productSKU;
    private Integer quantity;
}
