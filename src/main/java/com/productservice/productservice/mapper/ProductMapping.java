package com.productservice.productservice.mapper;

import com.productservice.productservice.dto.ProductResponseDto;
import com.productservice.productservice.entity.Product;

public class ProductMapping {

    public static ProductResponseDto toProductResponseDto(Product product) {
        ProductResponseDto productResponseDto=new ProductResponseDto();
        productResponseDto.setProductId(product.getProductId());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setName(product.getName());
        productResponseDto.setPrice(product.getPrice());
       // productResponseDto.setInStock(product.getInStock());
        return productResponseDto;

    }
    public static Product toProduct(ProductResponseDto productResponseDto) {
        Product product=new Product();
        product.setProductId(productResponseDto.getProductId());
        product.setDescription(productResponseDto.getDescription());
        product.setName(productResponseDto.getName());
        product.setPrice(productResponseDto.getPrice());
        return product;
    }
}
