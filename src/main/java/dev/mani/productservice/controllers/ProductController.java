package dev.mani.productservice.controllers;

import java.util.List;
import java.util.UUID;

import dev.mani.productservice.dtos.GenericProductDto;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.mani.productservice.exceptions.NotFoundException;
import dev.mani.productservice.models.Product;
import dev.mani.productservice.services.ProductService;
import lombok.Getter;
import lombok.Setter;

@Getter@Setter
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
	
	ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	@GetMapping("{id}")
	public GenericProductDto getProductById(@PathVariable("id") UUID id) throws EntityNotFoundException {
		return productService.getProductById(id);
	}
	
	@GetMapping
	public List<GenericProductDto> getAllProducts() {
		return productService.getAllProducts();
	}
	
	@DeleteMapping("{id}")
	public GenericProductDto deleteProductById(@PathVariable("id") UUID id) {
		return productService.deleteProductById(id);
	}
	
	@PutMapping("{id}")
	public GenericProductDto updateProductById(@PathVariable("id") UUID id, @RequestBody Product updatedProduct) {
		return productService.updateProductById(id, updatedProduct);
	}
	
	@PostMapping
	public GenericProductDto createProduct(@RequestBody Product product) {
		return productService.createProduct(product);
	}
}
