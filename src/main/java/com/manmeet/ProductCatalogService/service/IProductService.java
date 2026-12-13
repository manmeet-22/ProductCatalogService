package com.manmeet.ProductCatalogService.service;

import com.manmeet.ProductCatalogService.model.Product;

import java.util.List;

public interface IProductService {

    Product getProductDetailsById(Long id);

    Product replaceProduct(Long id, Product inputProduct);

    List<Product> getAllProducts();

    Product addProduct(Product product);

    void deleteProductById(Long id);
}
