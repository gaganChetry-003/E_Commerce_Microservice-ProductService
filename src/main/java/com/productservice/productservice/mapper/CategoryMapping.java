package com.productservice.productservice.mapper;

import com.productservice.productservice.dto.CategoryResponseDto;
import com.productservice.productservice.entity.Category;

public class CategoryMapping {

  public static CategoryResponseDto toCategoryResponseDto(Category category)
  {

      CategoryResponseDto responseDto=new CategoryResponseDto();
      responseDto.setCategoryId(category.getCategoryId());
      responseDto.setName(category.getName());
      responseDto.setDescription(category.getDescription());
      return responseDto;

  }

  public static Category toCategoryEntity(CategoryResponseDto categoryResponseDto)
  {
      Category category=new Category();
      category.setCategoryId(categoryResponseDto.getCategoryId());
      category.setName(categoryResponseDto.getName());
      category.setDescription(categoryResponseDto.getDescription());
      return category;
  }
}
