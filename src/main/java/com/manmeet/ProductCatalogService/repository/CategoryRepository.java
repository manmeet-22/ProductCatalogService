package com.manmeet.ProductCatalogService.repository;

import com.manmeet.ProductCatalogService.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query("SELECT c.name FROM Category c WHERE c.id = :id") // Named Assosciation Query
    //@Query("SELECT c.name FROM Category c WHERE c.id = ?1") // Positional Assosciation Query
    String getCategoryNameById(Long id);
}
