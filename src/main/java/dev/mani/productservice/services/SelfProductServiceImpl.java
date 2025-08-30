package dev.mani.productservice.services;

import dev.mani.productservice.dtos.GenericProductDto;
import dev.mani.productservice.models.Product;
import dev.mani.productservice.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Primary
@Service("selfProductServiceImpl")
@AllArgsConstructor
public class SelfProductServiceImpl implements ProductService {

    ProductRepository productRepository;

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
    public GenericProductDto getProductById(UUID id) {
        GenericProductDto genericProductDto = convertProductToGenericProductDto(productRepository.getReferenceById(id));
        return genericProductDto;
    }

    @Override
    public GenericProductDto createProduct(Product product) {
        return convertProductToGenericProductDto(productRepository.save(product));
    }

    @Override
    public List<GenericProductDto> getAllProducts() {
        List<GenericProductDto> genericProductDtos = new ArrayList<>();
        for (Product product : productRepository.findAll()) {
            genericProductDtos.add(convertProductToGenericProductDto(product));
        }
        return genericProductDtos;
    }

    @Override
    public GenericProductDto deleteProductById(UUID id) {
        GenericProductDto genericProductDto = getProductById(id);
        productRepository.deleteById(id);
        return genericProductDto;
    }

    @Override
    public GenericProductDto updateProductById(UUID id, Product updatedProduct) {
        Product product = new Product();
        product.setId(id);
        product.setTitle(updatedProduct.getTitle());
        product.setDescription(updatedProduct.getDescription());
        product.setImage(updatedProduct.getImage());
        product.setPrice(updatedProduct.getPrice());
        product.setCategory(updatedProduct.getCategory());
        productRepository.save(product);
        return convertProductToGenericProductDto(product);
    }
}
