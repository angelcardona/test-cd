package com.arka.arka_store.resources.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseResponse {
    private Long id;
    private LocalDateTime registerAt;
    private List<PurchaseItemResponse> items;
}
