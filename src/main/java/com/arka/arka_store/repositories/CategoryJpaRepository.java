package com.arka.arka_store.repositories;

import com.arka.arka_store.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryJpaRepository extends JpaRepository<Category,Long> {

}
