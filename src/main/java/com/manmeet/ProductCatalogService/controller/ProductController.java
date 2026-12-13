package com.manmeet.ProductCatalogService.controller;

import com.manmeet.ProductCatalogService.dto.CategoryDto;
import com.manmeet.ProductCatalogService.dto.ProductDto;
import com.manmeet.ProductCatalogService.model.Category;
import com.manmeet.ProductCatalogService.model.Product;
import com.manmeet.ProductCatalogService.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
//    @Qualifier("storageProductService")
    private IProductService productService;

    @GetMapping("/")
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        if (products == null) throw new RuntimeException("Products not found");
        List<ProductDto> responseProducts = new ArrayList<>();
        for (Product product: products) {
            ProductDto productDto = from(product);
            responseProducts.add(productDto);
        }
        return new ResponseEntity<>(responseProducts, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable("id") Long productid) {
        if (productid <= 0) throw new IllegalArgumentException("Product id must be greater than 0");

        Product product = productService.getProductDetailsById(productid);
        if (product == null) throw new RuntimeException("Product not found");
        ProductDto productDto = from(product);
        return new ResponseEntity<>(productDto, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> replaceProduct(@PathVariable("id") Long productid, @RequestBody ProductDto productDto) {
        Product inputProduct = from(productDto);
        Product updatedProduct = productService.replaceProduct(productid, inputProduct);
        if (updatedProduct == null) throw new RuntimeException("Product not found");
        return new ResponseEntity<>(from(updatedProduct), HttpStatus.OK);
    }

    @PostMapping("/")
    public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productDto) {
        Product inputProduct = from(productDto);
        Product addedProduct = productService.addProduct(inputProduct);
        if (addedProduct == null) throw new IllegalStateException("Failed to save the product");
        return new ResponseEntity<>(from(addedProduct), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable("id") Long productid) {
        productService.deleteProductById(productid);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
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
            categoryDto.setDescription(product.getCategory().getDescription());
            categoryDto.setName(product.getCategory().getName());
            categoryDto.setId(product.getCategory().getId());
            productDto.setCategory(categoryDto);
        }
        return productDto;
    }

    private Product from(ProductDto productDto) {
        Product product = new Product();
        product.setName(productDto.getName());
        product.setId(productDto.getId());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setImageUrl(productDto.getImageUrl());
        if (productDto.getCategory() != null) {
            Category category = new Category();
            category.setDescription(productDto.getCategory().getDescription());
            category.setName(productDto.getCategory().getName());
            category.setId(productDto.getCategory().getId());
            product.setCategory(category);
        }
        return product;
    }
}
