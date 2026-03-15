package com.productservice.productservice.dto;


import lombok.Data;

@Data
public class ProductRequestDto {

    private String name;
    private String descriptiion;
    private Double price;
    private Integer stockQuantity;
    private String categoryId;
}
