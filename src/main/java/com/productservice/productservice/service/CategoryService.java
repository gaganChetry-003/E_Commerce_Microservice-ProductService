package com.productservice.productservice.service;

import com.productservice.productservice.dto.CategoryRequestDto;
import com.productservice.productservice.dto.CategoryResponseDto;
import com.productservice.productservice.dto.ExtendedCategoryResponseDto;

import java.util.List;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto);
    ExtendedCategoryResponseDto getCategoryById(String categoryId);
    List<CategoryResponseDto> getAllCategories();
    CategoryResponseDto updateCategory(CategoryRequestDto categoryRequestDto);
    void deleteCategory(String categoryId);
}
