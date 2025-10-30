package com.arka.arka_store.repositories;

import com.arka.arka_store.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerJpaRepository extends JpaRepository<Customer,Long> {
    Boolean existsByDNI(String DNI);
    Optional<Customer> findByDNI(String DNI);
}
