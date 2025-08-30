package dev.mani.productservice.controllers;

import dev.mani.productservice.dtos.GenericCategoryDto;
import dev.mani.productservice.dtos.GenericProductDto;
import dev.mani.productservice.services.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoryService;

    @GetMapping
    public List<GenericCategoryDto> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{categoryName}")
    public List<GenericProductDto> getAllProductsInCategory(@PathVariable("categoryName") String categoryName) {
        return categoryService.getAllProductsInCategory(categoryName);
    }
}
