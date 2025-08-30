package dev.mani.productservice.services;

import dev.mani.productservice.dtos.GenericCategoryDto;
import dev.mani.productservice.dtos.GenericProductDto;
import dev.mani.productservice.models.Category;
import dev.mani.productservice.models.Product;
import dev.mani.productservice.repositories.CategoryRepository;
import dev.mani.productservice.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Primary
@Service("selfCategoryServiceImpl")
@AllArgsConstructor
public class SelfCategoryServiceImpl implements CategoryService {

    CategoryRepository categoryRepository;
    ProductRepository productRepository;

    private GenericCategoryDto convertCategoryToGenericCategoryDto(Category category) {
        GenericCategoryDto genericCategoryDto = new GenericCategoryDto();
        genericCategoryDto.setName(category.getName());

        return genericCategoryDto;
    }

    private GenericProductDto convertProductToGenericProductDto(Product product) {
        GenericProductDto genericProductDto = new GenericProductDto();
        genericProductDto.setId(product.getId());
        genericProductDto.setTitle(product.getTitle());
        genericProductDto.setDescription(product.getDescription());
        genericProductDto.setImage(product.getImage());
        genericProductDto.setPrice(product.getPrice());
        genericProductDto.setCategory(product.getCategory().getName());
        return genericProductDto;
    }

    @Override
    public List<GenericCategoryDto> getAllCategories() {
        List<GenericCategoryDto> genericCategoryDtos = new ArrayList<>();

        for (Category category : categoryRepository.findAll()) {
            genericCategoryDtos.add(convertCategoryToGenericCategoryDto(category));
        }

        return genericCategoryDtos;
    }

    @Override
    public List<GenericProductDto> getAllProductsInCategory(String categoryName) {
        List<Category> categories = categoryRepository.findAllByName(categoryName.toLowerCase());
        List<GenericProductDto> genericProductDtos = new ArrayList<>();
        List<UUID> category_ids = new ArrayList<>();

        for (Category category : categories) {
            category_ids.add(category.getId());
        }

        for (Product product : productRepository.findProductsByCategory_IdIn(category_ids)) {
            genericProductDtos.add(convertProductToGenericProductDto(product));
        }


        return genericProductDtos;
    }
}
