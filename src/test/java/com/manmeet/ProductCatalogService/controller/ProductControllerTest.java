package com.manmeet.ProductCatalogService.controller;

import com.manmeet.ProductCatalogService.dto.ProductDto;
import com.manmeet.ProductCatalogService.model.Product;
import com.manmeet.ProductCatalogService.service.IProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;
import org.mockito.ArgumentCaptor;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static com.manmeet.ProductCatalogService.controller.util.ProductTestDataUtil.*;

@SpringBootTest
public class ProductControllerTest {

    @MockBean
    private IProductService productService;

    @Autowired
    private ProductController productController;

    @Test
    public void testGetAllProducts_withProductsAndEmptyResult_returnsMappedProducts() {
        when(productService.getAllProducts()).thenReturn(
                List.of(laptop(), desk()),
                Collections.emptyList());

        ResponseEntity<List<ProductDto>> response = productController.getAllProducts();
        assertEquals(200, response.getStatusCode().value());
        assertEquals(2, response.getBody().size());

        ProductDto laptop = response.getBody().get(0);
        assertEquals(2L, laptop.getId());
        assertEquals("Laptop", laptop.getName());
        assertEquals("Portable computer", laptop.getDescription());
        assertEquals(899.99, laptop.getPrice());
        assertEquals("/laptop.png", laptop.getImageUrl());
        assertEquals(7L, laptop.getCategory().getId());
        assertEquals("Electronics", laptop.getCategory().getName());
        assertEquals("Electronic devices", laptop.getCategory().getDescription());

        ProductDto desk = response.getBody().get(1);
        assertEquals(3L, desk.getId());
        assertNull(desk.getCategory());

        ResponseEntity<List<ProductDto>> emptyResponse = productController.getAllProducts();
        assertEquals(200, emptyResponse.getStatusCode().value());
        assertTrue(emptyResponse.getBody().isEmpty());
    }

    @Test
    public void testGetAllProducts_withNullResult_throwsRuntimeException() {
        when(productService.getAllProducts()).thenReturn(null);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> productController.getAllProducts());
        assertEquals("Products not found", exception.getMessage());
    }

    @Test
    public void testGetProductById_withValidProductId_returnsProductSuccessfully() {
        Product product = product(2L, "Laptop", "Portable computer", 899.99, "/laptop.png");
        product.setCategory(category(7L, "Electronics", "Electronic devices"));
        when(productService.getProductDetailsById(2L)).thenReturn(product);

        ResponseEntity<ProductDto> response = productController.getProductById(2L);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(2L, response.getBody().getId());
        assertEquals("Laptop", response.getBody().getName());
        assertEquals("Portable computer", response.getBody().getDescription());
        assertEquals(899.99, response.getBody().getPrice());
        assertEquals("/laptop.png", response.getBody().getImageUrl());
        assertEquals("Electronics", response.getBody().getCategory().getName());
        assertEquals("Electronic devices", response.getBody().getCategory().getDescription());
    }

    @Test
    public void testGetProductById_withNegativeProductId_resultsInIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> productController.getProductById(-2L));
        assertEquals("Product id must be greater than 0", exception.getMessage());

        assertThrows(IllegalArgumentException.class, () -> productController.getProductById(0L));
        verifyNoInteractions(productService);
    }

    @Test
    public void testGetProductById_withMissingProduct_throwsRuntimeException() {
        when(productService.getProductDetailsById(2L)).thenReturn(null);

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> productController.getProductById(2L));
        assertEquals("Product not found", exception.getMessage());
    }

    @Test
    public void testReplaceProduct_withCategory_mapsInputAndUpdatedProduct() {
        ProductDto input = updatedLaptopDto();
        when(productService.replaceProduct(eq(2L), any(Product.class))).thenReturn(updatedLaptop());

        ResponseEntity<ProductDto> response = productController.replaceProduct(2L, input);

        assertEquals(200, response.getStatusCode().value());
        assertEquals("Updated laptop", response.getBody().getName());
        assertEquals("Electronics", response.getBody().getCategory().getName());
        assertEquals("Electronic devices", response.getBody().getCategory().getDescription());

        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        verify(productService).replaceProduct(eq(2L), productCaptor.capture());
        Product mappedInput = productCaptor.getValue();
        assertEquals(2L, mappedInput.getId());
        assertEquals("Updated laptop", mappedInput.getName());
        assertEquals("Updated description", mappedInput.getDescription());
        assertEquals(999.0, mappedInput.getPrice());
        assertEquals("/updated.png", mappedInput.getImageUrl());
        assertEquals(7L, mappedInput.getCategory().getId());
        assertEquals("Electronics", mappedInput.getCategory().getName());
        assertEquals("Electronic devices", mappedInput.getCategory().getDescription());
    }

    @Test
    public void testReplaceProduct_withMissingUpdatedProduct_throwsRuntimeException() {
        when(productService.replaceProduct(eq(2L), any(Product.class))).thenReturn(null);

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> productController.replaceProduct(2L, new ProductDto()));
        assertEquals("Product not found", exception.getMessage());
    }

    @Test
    public void testAddProduct_withValidProduct_returnsCreatedResponse() {
        ProductDto input = newDeskDto();
        when(productService.addProduct(any(Product.class))).thenReturn(addedDesk());

        ResponseEntity<ProductDto> response = productController.addProduct(input);

        assertEquals(201, response.getStatusCode().value());
        assertEquals(4L, response.getBody().getId());
        assertEquals("Desk", response.getBody().getName());
        assertEquals("Office desk", response.getBody().getDescription());
        assertEquals(150.0, response.getBody().getPrice());
        assertEquals("/desk.png", response.getBody().getImageUrl());
        assertNull(response.getBody().getCategory());

        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        verify(productService).addProduct(productCaptor.capture());
        Product mappedInput = productCaptor.getValue();
        assertEquals(0L, mappedInput.getId());
        assertEquals("Desk", mappedInput.getName());
        assertEquals("Office desk", mappedInput.getDescription());
        assertEquals(150.0, mappedInput.getPrice());
        assertEquals("/desk.png", mappedInput.getImageUrl());
        assertNull(mappedInput.getCategory());
    }

    @Test
    public void testAddProduct_whenServiceReturnsNull_throwsIllegalStateException() {
        when(productService.addProduct(any(Product.class))).thenReturn(null);

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> productController.addProduct(new ProductDto()));
        assertEquals("Failed to save the product", exception.getMessage());
    }

    @Test
    public void testDeleteProduct_returnsNoContentAndDelegatesToService() {
        ResponseEntity<Void> response = productController.deleteProduct(2L);

        assertEquals(204, response.getStatusCode().value());
        assertNull(response.getBody());
        verify(productService).deleteProductById(2L);
    }

}
