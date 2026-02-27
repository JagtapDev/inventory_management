package com.backend_journey.inventry_management.dto;

import lombok.Data;

@Data
public class InventryResponseDto {

    public Long product_id;
    public String product_name;
    public Long product_price;
    public Long product_quantity;
    public Long total_price;

}
