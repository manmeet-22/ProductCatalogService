package com.manmeet.ProductCatalogService.tableInheritance.tableperclass;


import jakarta.persistence.Entity;

@Entity(name = "mentor_tpc")
public class Mentor extends User {
    private Double ratings;
}
