package com.manmeet.ProductCatalogService.tableInheritance.joinedclass;


import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;

@Entity(name = "mentor_jc")
@PrimaryKeyJoinColumn(name = "user_id")
public class Mentor extends User {
    private Double ratings;
}
