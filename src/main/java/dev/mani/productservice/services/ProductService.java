package dev.mani.productservice.services;

import java.util.List;
import java.util.UUID;

import dev.mani.productservice.dtos.GenericProductDto;
import dev.mani.productservice.exceptions.NotFoundException;
import dev.mani.productservice.models.Product;


public interface ProductService {
	GenericProductDto getProductById(UUID id);
	
	GenericProductDto createProduct(Product product);

	List<GenericProductDto> getAllProducts();
	
	GenericProductDto deleteProductById(UUID id);
	
	GenericProductDto updateProductById(UUID id, Product updatedProduct);
}
