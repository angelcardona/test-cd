package com.arka.arka_store.mapper;

import com.arka.arka_store.models.Purchase;
import com.arka.arka_store.models.PurchaseItem;
import com.arka.arka_store.resources.request.PurchaseItemRequest;
import com.arka.arka_store.resources.request.PurchaseRequest;
import com.arka.arka_store.resources.response.PurchaseItemResponse;
import com.arka.arka_store.resources.response.PurchaseResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PurchaseMapper {
    public Purchase purchaseRequestToDomain(PurchaseRequest purchaseRequest){
        List<PurchaseItem> items=purchaseRequest.getPurchasesItems()
                .stream().map(this::purchaseRequestItemToDomain).toList();
        return new Purchase(
                items
        );
    }
    public PurchaseResponse purchaseRequestToDomain(Purchase purchase){
        List<PurchaseItemResponse> items=purchase.getItems()
                .stream().map(this::purchaseItemToResponseItem).toList();
        return new PurchaseResponse(
                purchase.getId(),
                purchase.getRegisterAt(),
                items
        );
    }

    private PurchaseItem purchaseRequestItemToDomain(PurchaseItemRequest item){
        return new PurchaseItem(
                item.getProductSKU(),
                item.getQuantity()
        );

    }
    private PurchaseItemResponse purchaseItemToResponseItem(PurchaseItem item){
        return new PurchaseItemResponse(
                item.getProductSKU(),
                item.getQuantity()
        );
    }
}
