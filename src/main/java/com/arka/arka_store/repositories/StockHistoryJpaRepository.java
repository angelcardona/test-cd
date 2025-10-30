package com.arka.arka_store.repositories;


import com.arka.arka_store.models.StockHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockHistoryJpaRepository extends JpaRepository<StockHistory,Long> {
    List<StockHistory> findAllHistoryByProductSKU(String SKU);
}
