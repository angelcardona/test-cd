package com.arka.arka_store.resources.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseRequest {

    private List<PurchaseItemRequest> purchasesItems;

}
