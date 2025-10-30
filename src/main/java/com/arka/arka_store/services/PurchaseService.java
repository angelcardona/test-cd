package com.arka.arka_store.services;

import com.arka.arka_store.mapper.PurchaseMapper;
import com.arka.arka_store.models.Product;
import com.arka.arka_store.models.Purchase;
import com.arka.arka_store.models.PurchaseItem;
import com.arka.arka_store.models.StockHistory;
import com.arka.arka_store.repositories.PurchaseJpaRepository;
import com.arka.arka_store.resources.request.PurchaseRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseService {
    private final PurchaseJpaRepository repository;
    private final ProductService productService;
    private final PurchaseMapper mapper;
    private final StockHistoryService stockHistoryService;

    public Purchase createPurchase(PurchaseRequest purchaseRequest){
        Purchase newPurchase=mapper.purchaseRequestToDomain(purchaseRequest);
        for (PurchaseItem item :newPurchase.getItems()){
            Product product=productService.getBySku(item.getProductSKU());
            Product updateProduct= productService.incrementStock(product.getSku(), item.getQuantity());
            StockHistory stockHistory= new StockHistory(product.getSku(),product.getTotalStock(), updateProduct.getTotalStock());
            stockHistory.assignReasonLikePurchase();
            stockHistoryService.createHistoryStock(stockHistory);
        }
        return repository.save(newPurchase);

    }
    public void deletePurchase(Long purchaseId){
        repository.deleteById(purchaseId);
    }
    public Purchase getPurchaseById(Long purchaseId){
        return repository.findById(purchaseId).orElseThrow(()->new IllegalArgumentException("Purchase not Found By Id"));
    }
    public List<Purchase> getAll(){
        return repository.findAll();
    }


}
