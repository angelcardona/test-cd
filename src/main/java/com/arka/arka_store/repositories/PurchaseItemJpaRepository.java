package com.arka.arka_store.repositories;

import com.arka.arka_store.models.PurchaseItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseItemJpaRepository extends JpaRepository<PurchaseItem,Long> {
}
