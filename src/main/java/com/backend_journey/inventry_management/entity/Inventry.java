package com.backend_journey.inventry_management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Inventry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long product_id;
    public String product_name;
    public long product_quantity;
    public long product_price;
    public long total_price;

}
