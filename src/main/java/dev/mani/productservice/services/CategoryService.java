package dev.mani.productservice.services;

import dev.mani.productservice.dtos.GenericCategoryDto;
import dev.mani.productservice.dtos.GenericProductDto;

import java.util.List;

public interface CategoryService {
    List<GenericCategoryDto> getAllCategories();

    List<GenericProductDto> getAllProductsInCategory(String category);
}
