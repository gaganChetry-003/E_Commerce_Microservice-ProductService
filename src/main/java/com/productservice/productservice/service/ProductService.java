package com.productservice.productservice.service;

import com.productservice.productservice.dto.ProductRequestDto;
import com.productservice.productservice.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {
    ProductResponseDto createproduct(ProductRequestDto productRequestDto);
    ProductResponseDto getProductById(String productId);
    List<ProductResponseDto> getAllProducts();
    ProductResponseDto updateStock(String productId,Integer stockQuantity);


}
