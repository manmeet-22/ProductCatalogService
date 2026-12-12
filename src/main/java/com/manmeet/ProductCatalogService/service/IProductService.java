package com.manmeet.ProductCatalogService.service;

import com.manmeet.ProductCatalogService.model.Product;

import java.util.List;

public interface IProductService {

    Product getProductDetailsById(long id);

    Product replaceProduct(long id, Product inputProduct);

    List<Product> getAllProducts();

}
