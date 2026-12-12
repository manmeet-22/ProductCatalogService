package com.manmeet.ProductCatalogService.controller;

import com.manmeet.ProductCatalogService.dto.CategoryDto;
import com.manmeet.ProductCatalogService.dto.ProductDto;
import com.manmeet.ProductCatalogService.model.Product;
import com.manmeet.ProductCatalogService.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController("/")
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping("products")
    public List<ProductDto> getAllProducts() {
//        Product product = new Product();
//        product.setId(1L);
//        product.setName("Iphone 18");
//        List<Product> products = new ArrayList<>();
//        products.add(product);
        return null;
    }
    @GetMapping("products/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable("id") Long productid) {
        Product product = productService.getProductDetailsById(productid);
        if (product == null) return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        ProductDto productDto = from(product);
        return new ResponseEntity<>(productDto, HttpStatus.OK);
    }

    private ProductDto from(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setId(product.getId());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setImageUrl(product.getImageUrl());
        if (product.getCategory() != null) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setDescription(product.getDescription());
            categoryDto.setName(product.getName());
            categoryDto.setId(product.getCategory().getId());
            productDto.setCategory(categoryDto);
        }
        return productDto;
    }
}
