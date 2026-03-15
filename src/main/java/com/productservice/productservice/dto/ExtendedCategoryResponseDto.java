package com.productservice.productservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;



@AllArgsConstructor
@NoArgsConstructor
@Data
public class ExtendedCategoryResponseDto extends CategoryResponseDto {

    private List<ProductResponseDto> products;

    public ExtendedCategoryResponseDto(String categoryId,
                                       String name,
                                       String description,
                                       List<ProductResponseDto> products) {

        super(categoryId, name, description);
        this.products = products;
    }
}