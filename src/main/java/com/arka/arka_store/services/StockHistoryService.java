package com.arka.arka_store.services;

import com.arka.arka_store.models.StockHistory;
import com.arka.arka_store.repositories.StockHistoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockHistoryService {

    private final StockHistoryJpaRepository repository;

    public void createHistoryStock(StockHistory stockHistory){
        repository.save(stockHistory);
    }
    public List<StockHistory> getByProductSKU(String SKU){
        return repository.findAllHistoryByProductSKU(SKU);
    }
    public StockHistory getByStockHistoryId(Long id){
        return repository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("History Not Found By Id"+id));
    }

}
