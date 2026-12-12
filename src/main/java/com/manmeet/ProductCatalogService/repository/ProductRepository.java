package com.manmeet.ProductCatalogService.repository;

import com.manmeet.ProductCatalogService.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
