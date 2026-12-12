package com.manmeet.ProductCatalogService.service;

import com.manmeet.ProductCatalogService.client.FakeStoreApiClient;
import com.manmeet.ProductCatalogService.dto.FakeStoreProductDto;
import com.manmeet.ProductCatalogService.dto.ProductDto;
import com.manmeet.ProductCatalogService.model.Category;
import com.manmeet.ProductCatalogService.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ProductService implements IProductService {

    @Autowired
    private RestTemplateBuilder restTemplateBuilder;

    @Autowired
    private FakeStoreApiClient fakeStoreApiClient;

    @Override
    public Product getProductDetailsById(long id) {
        FakeStoreProductDto fakeStoreProductDto = fakeStoreApiClient.getProductById(id);
        if (fakeStoreProductDto != null) {
            return from(fakeStoreProductDto);
        }
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        FakeStoreProductDto[] fakeStoreProductDtos = fakeStoreApiClient.getAllProducts();
        if (fakeStoreProductDtos != null) {
            return List.of(fakeStoreProductDtos).stream().map(this::from).toList();
        }
        return null;
    }


    @Override
    public Product replaceProduct(long id, Product inputProduct) {
        FakeStoreProductDto fakeStoreProductDtoInputProduct = from(inputProduct);
        FakeStoreProductDto fakeStoreProductDtoUpdatedProduct = fakeStoreApiClient.replaceProduct(id, fakeStoreProductDtoInputProduct);
        if (fakeStoreProductDtoUpdatedProduct != null) {
            return from(fakeStoreProductDtoUpdatedProduct);
        }
        return null;
    }



    private Product from(FakeStoreProductDto fakeStoreProductDto) {
        Product product = new Product();
        product.setId(fakeStoreProductDto.getId());
        product.setName(fakeStoreProductDto.getTitle());
        product.setDescription(fakeStoreProductDto.getDescription());
        product.setPrice(fakeStoreProductDto.getPrice());
        product.setImageUrl(fakeStoreProductDto.getImage());
        Category category = new Category();
        category.setName(fakeStoreProductDto.getCategory());
        product.setCategory(category);
        return product;
    }

    private FakeStoreProductDto from(Product product) {
        FakeStoreProductDto fakeStoreProductDto = new FakeStoreProductDto();
        fakeStoreProductDto.setId(product.getId());
        fakeStoreProductDto.setTitle(product.getName());
        fakeStoreProductDto.setDescription(product.getDescription());
        fakeStoreProductDto.setPrice(product.getPrice());
        fakeStoreProductDto.setImage(product.getImageUrl());
        if (product.getCategory() != null) {
            fakeStoreProductDto.setCategory(product.getCategory().getName());
        }
        return fakeStoreProductDto;
    }
}
