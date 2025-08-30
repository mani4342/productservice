package dev.mani.productservice.controllers;

import dev.mani.productservice.dtos.GenericProductDto;
import dev.mani.productservice.exceptions.NotFoundException;
import dev.mani.productservice.models.Product;
import dev.mani.productservice.services.ProductService;
import jakarta.persistence.EntityNotFoundException;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@SpringBootTest
class ProductControllerTest {

    @Autowired
    private ProductController productController;
    @MockBean
    private ProductService productService;

    @Test
    void shouldReturnNullWhenProductDoesntExist() throws NotFoundException {
        UUID id = UUID.randomUUID();
//        assertThrows(NotFoundException.class, () -> productService.getProductById(id));
        assert(productController.getProductById(id) == null);
        when(
                productService.getProductById(id)
        ).thenReturn(null);
//                .thenThrow(new EntityNotFoundException());
    }

}