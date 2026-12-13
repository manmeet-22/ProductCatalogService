package com.manmeet.ProductCatalogService.tableInheritance.singletable;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name = "mentor_st")
@DiscriminatorValue(value = "MENTOR")
public class Mentor extends User {
    private Double ratings;
}
