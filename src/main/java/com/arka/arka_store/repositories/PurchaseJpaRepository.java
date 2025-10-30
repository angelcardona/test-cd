package com.arka.arka_store.repositories;

import com.arka.arka_store.models.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseJpaRepository extends JpaRepository<Purchase,Long> {
}
