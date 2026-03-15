package com.productservice.productservice.service.impl;

import com.productservice.productservice.dto.CategoryRequestDto;
import com.productservice.productservice.dto.CategoryResponseDto;
import com.productservice.productservice.dto.ExtendedCategoryResponseDto;
import com.productservice.productservice.dto.ProductResponseDto;
import com.productservice.productservice.entity.Category;
import com.productservice.productservice.entity.Product;
import com.productservice.productservice.mapper.CategoryMapping;
import com.productservice.productservice.mapper.ProductMapping;
import com.productservice.productservice.repository.CategoryRepository;
import com.productservice.productservice.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {
        Category category = new Category();
        category.setName(categoryRequestDto.getName());
        category.setDescription(categoryRequestDto.getDescription());
        Category savedCategory=categoryRepository.save(category);
        return CategoryMapping.toCategoryResponseDto(savedCategory);
    }

    @Override
    public ExtendedCategoryResponseDto getCategoryById(String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new RuntimeException("Category not found"));
        return convertToExtendedCategoryResponseDto(category);
                //CategoryMapping.toCategoryResponseDto(category);

    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {

        List<Category> categoryList = categoryRepository.findAll();

        List<CategoryResponseDto> categoryResponseDtos = new ArrayList<>();

        for (Category category : categoryList) {
            categoryResponseDtos.add(convertToExtendedCategoryResponseDto(category));
        }

        return categoryResponseDtos;
    }

    @Override
    public CategoryResponseDto updateCategory(CategoryRequestDto categoryRequestDto) {
        return null;
    }

    @Override
    public void deleteCategory(String categoryId) {

    }
    private ExtendedCategoryResponseDto convertToExtendedCategoryResponseDto(Category category) {

        List<ProductResponseDto> products = category.getProducts()
                .stream()
                .map(ProductMapping::toProductResponseDto)
                .toList();

        return new ExtendedCategoryResponseDto(
                category.getCategoryId(),
                category.getName(),
                category.getDescription(),
                products
        );
    }
}
