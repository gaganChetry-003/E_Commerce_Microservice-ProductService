package com.productservice.productservice.service.impl;


import com.productservice.productservice.dto.ProductRequestDto;
import com.productservice.productservice.dto.ProductResponseDto;
import com.productservice.productservice.entity.Category;
import com.productservice.productservice.entity.Product;
import com.productservice.productservice.repository.CategoryRepository;
import com.productservice.productservice.repository.ProductRepository;
import com.productservice.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;


    @Override
    public ProductResponseDto createproduct(ProductRequestDto productRequestDto) {

        Category category=categoryRepository.findById(productRequestDto.getCategoryId())
                .orElseThrow(()->new RuntimeException("Category not found"));

    Product product=new Product();

    product.setName(productRequestDto.getName());
    product.setDescription(productRequestDto.getDescriptiion());
    product.setPrice(productRequestDto.getPrice());
    product.setCategory(category);
    product.setStockQuantity(productRequestDto.getStockQuantity());
    Product savedProduct=productRepository.save(product);
    return convertToDto(savedProduct);
    }

    @Override
    public ProductResponseDto getProductById(String productId) {
        return null;
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll().stream().map(product -> convertToDto(product)).collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto updateStock(String productId, Integer stockQuantity) {
        Product product=productRepository.findById(productId).orElseThrow(()->new RuntimeException("Product not found"));
         product.setStockQuantity(stockQuantity);
         productRepository.save(product);
         return convertToDto(product);

    }

    private ProductResponseDto convertToDto(Product product)
    {
        ProductResponseDto productResponseDto=new ProductResponseDto();
        productResponseDto.setProductId(product.getProductId());
        productResponseDto.setName(product.getName());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setPrice(product.getPrice());
        productResponseDto.setStockQuantity(product.getStockQuantity());
       // productResponseDto.setInStock(product.getInStock());
        productResponseDto.setCategoryName(product.getCategory().getName());
        return productResponseDto;
    }

}
