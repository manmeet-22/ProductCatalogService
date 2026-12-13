package com.manmeet.ProductCatalogService.tableInheritance.singletable;

import jakarta.persistence.*;

import java.util.UUID;



@Entity(name = "user_st")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
public class User {
    @Id
    private UUID id;
    private String name;
}
