package com.manmeet.ProductCatalogService.service;

import com.manmeet.ProductCatalogService.model.Product;
import com.manmeet.ProductCatalogService.model.State;
import com.manmeet.ProductCatalogService.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Primary
public class StorageProductService implements IProductService {

    @Autowired
    private ProductRepository productRepository;


    @Override
    public Product getProductDetailsById(Long id) {
        Optional<Product> productOptional = productRepository.findById(id);
        return productOptional.orElse(null);
    }

    @Override
    public Product replaceProduct(Long id, Product inputProduct) {
        Product existingProd = getProductDetailsById(id);
        if (existingProd == null) {
            throw new RuntimeException("Product with id " + id + " does not exist");
        }
        inputProduct.setId(id);
        return productRepository.save(inputProduct);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();

    }

    @Override
    public Product addProduct(Product product) {
        Product existingProd = getProductDetailsById(product.getId());
        if (existingProd != null) {
            throw new RuntimeException("Product with id " + product.getId() + " already exists");
        }
        return productRepository.save(product);
    }

    @Override
    public void deleteProductById(Long id) {
        Product existingProd = getProductDetailsById(id);
        if (existingProd == null) {
            throw new RuntimeException("Product with id " + id + " does not exist");
        }
        if (existingProd.getState().equals(State.ACTIVE)) {
            existingProd.setState(State.DELETED);
            productRepository.save(existingProd);
        } else {
            productRepository.deleteById(id);
        }
    }
}
