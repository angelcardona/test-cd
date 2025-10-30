package com.arka.arka_store.repositories;

import com.arka.arka_store.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductJpaRepository extends JpaRepository<Product,Long> {
    Optional<Product> findBySku(String sku);
    Boolean existsBySku(String sku);
}
