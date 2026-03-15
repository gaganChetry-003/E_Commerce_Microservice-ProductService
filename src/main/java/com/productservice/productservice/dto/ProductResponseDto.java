package com.productservice.productservice.dto;

import lombok.Data;

@Data
public class ProductResponseDto {
    private String productId;
    private String name;
    private String description;
    private Double price;
    private Integer stockQuantity;
    private String categoryName;
}
