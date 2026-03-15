package com.productservice.productservice.controllers;

import com.productservice.productservice.dto.CategoryRequestDto;
import com.productservice.productservice.dto.CategoryResponseDto;
import com.productservice.productservice.dto.ExtendedCategoryResponseDto;
import com.productservice.productservice.entity.Category;
import com.productservice.productservice.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public CategoryResponseDto createCategory(@RequestBody CategoryRequestDto categoryRequestDto)
    {
        return categoryService.createCategory(categoryRequestDto);
    }


@GetMapping
    public List<CategoryResponseDto> getAllCategories()
    {
        return categoryService.getAllCategories();
    }
    @GetMapping("/{categoryId}")
    public ExtendedCategoryResponseDto getCategoryById(@PathVariable String categoryId)
    {
        return categoryService.getCategoryById(categoryId);
    }

}
