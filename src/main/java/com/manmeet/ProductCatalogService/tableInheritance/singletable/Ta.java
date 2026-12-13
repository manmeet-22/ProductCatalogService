package com.manmeet.ProductCatalogService.tableInheritance.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;

@Entity(name = "ta_st")
@DiscriminatorValue(value = "TA")
public class Ta extends User {
    private Long numberOfHours;
}
