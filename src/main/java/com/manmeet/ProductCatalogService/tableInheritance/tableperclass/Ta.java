package com.manmeet.ProductCatalogService.tableInheritance.tableperclass;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;

@Entity(name = "ta_tpc")
public class Ta extends User {
    private Long numberOfHours;
}
