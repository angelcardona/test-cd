package com.arka.arka_store.repositories;

import com.arka.arka_store.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemJpaRepository extends JpaRepository<Item,Long> {
}
