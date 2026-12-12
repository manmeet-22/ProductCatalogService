package com.manmeet.ProductCatalogService.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product extends BaseModel {
    private String description;
    private Double price;
    private String imageUrl;
    private Category category;
    private Double commission; //sensitive
    private Boolean isPrimeSaleSpecific; //sensitive
}
