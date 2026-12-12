package com.manmeet.ProductCatalogService.dto;

import com.manmeet.ProductCatalogService.model.Category;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductDto {
    private long id;
    private String title;
    private String description;
    private Double price;
    private String image;
    private String category;
}
