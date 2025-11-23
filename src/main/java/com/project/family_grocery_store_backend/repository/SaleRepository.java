package com.project.family_grocery_store_backend.repository;

import com.project.family_grocery_store_backend.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    Sale findById(Long id);
}
