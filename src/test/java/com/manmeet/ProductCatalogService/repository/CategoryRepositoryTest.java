package com.manmeet.ProductCatalogService.repository;

import com.manmeet.ProductCatalogService.model.Category;
import com.manmeet.ProductCatalogService.model.Product;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CategoryRepositoryTest {

    @Autowired
    CategoryRepository categoryRepository;

    @Test
    @Transactional
    public void testFetchTypes() {
        Category category = categoryRepository.findById(1L).get();
        System.out.println(category.getName());
//        for (Product product : category.getProducts()) {
//            System.out.println(product.getName());
//        }
    }

    @Test
    @Transactional
    public void testSomething() {
        for (Category category : categoryRepository.findAll()) {
            System.out.println(category.getName());
            for (Product product : category.getProducts()) {
                System.out.println(product.getName());
            }
        }
    }

    @Test
    @Transactional
    public void testQuery() {
        String categoryName = categoryRepository.getCategoryNameById(5L);
        System.out.println(categoryName);
    }

}
