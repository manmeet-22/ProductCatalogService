package com.manmeet.ProductCatalogService.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.manmeet.ProductCatalogService.dto.ProductDto;
import com.manmeet.ProductCatalogService.model.Product;
import com.manmeet.ProductCatalogService.service.IProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static com.manmeet.ProductCatalogService.controller.util.ProductTestDataUtil.*;

@WebMvcTest(ProductController.class)
public class ProductControllerMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IProductService productService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetProductById_withMissingProduct_returnsNotFoundContent() throws Exception {
        mockMvc.perform(get("/products/2"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Product not found"));
    }


    @Test
    public void testGetProductById_withValidProductId_returnsProductContent() throws Exception {
        when(productService.getProductDetailsById(2L)).thenReturn(laptop());

        mockMvc.perform(get("/products/2"))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(laptopDto())));
    }

    @Test
    public void testGetProductById_withNonPositiveId_returnsBadRequestContent() throws Exception {
        mockMvc.perform(get("/products/0"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Product id must be greater than 0"));
        verifyNoInteractions(productService);
    }

    @Test
    public void testGetAllProducts_withProducts_returnsProductListContent() throws Exception {
        when(productService.getAllProducts()).thenReturn(List.of(laptop(), desk()));

        mockMvc.perform(get("/products/"))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(List.of(laptopDto(), deskDto()))));
    }

    @Test
    public void testGetAllProducts_withEmptyResult_returnsEmptyListContent() throws Exception {
        when(productService.getAllProducts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/products/"))
                .andExpect(status().isOk())
                .andExpect(content().string("[]"));
    }

    @Test
    public void testGetAllProducts_withNullResult_returnsNotFoundContent() throws Exception {
        when(productService.getAllProducts()).thenReturn(null);

        mockMvc.perform(get("/products/"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Products not found"));
    }

    @Test
    public void testReplaceProduct_withCategory_returnsUpdatedProductContent() throws Exception {
        when(productService.replaceProduct(eq(2L), any(Product.class))).thenReturn(updatedLaptop());

        mockMvc.perform(put("/products/2")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedLaptopDto())))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(updatedLaptopDto())));
    }

    @Test
    public void testReplaceProduct_whenServiceReturnsNull_returnsNotFoundContent() throws Exception {
        when(productService.replaceProduct(eq(2L), any(Product.class))).thenReturn(null);

        mockMvc.perform(put("/products/2")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedLaptopDto())))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Product not found"));
    }

    @Test
    public void testAddProduct_withValidProduct_returnsCreatedContent() throws Exception {
        when(productService.addProduct(any(Product.class))).thenReturn(addedDesk());

        mockMvc.perform(post("/products/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newDeskDto())))
                .andExpect(status().isCreated())
                .andExpect(content().string(objectMapper.writeValueAsString(addedDeskDto())));
    }

    @Test
    public void testAddProduct_whenServiceReturnsNull_returnsNotFoundContent() throws Exception {
        when(productService.addProduct(any(Product.class))).thenReturn(null);

        mockMvc.perform(post("/products/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new ProductDto())))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Failed to save the product"));
    }

    @Test
    public void testDeleteProduct_returnsNoContent() throws Exception {
        mockMvc.perform(delete("/products/2"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(productService).deleteProductById(2L);
    }


}
