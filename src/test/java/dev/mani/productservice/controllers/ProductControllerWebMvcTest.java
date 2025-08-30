package dev.mani.productservice.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.mani.productservice.dtos.ExceptionDto;
import dev.mani.productservice.dtos.GenericProductDto;
import dev.mani.productservice.exceptions.NotFoundException;
import dev.mani.productservice.services.ProductService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
public class ProductControllerWebMvcTest {

    @Autowired
    MockMvc mockMvc;
    @MockBean
    ProductService productService;

    @Test
    void returnHTTPStatusNotFoundWhenProductDoesntExist () throws Exception {
        UUID id = UUID.randomUUID();
        ObjectMapper objectMapper = new ObjectMapper();

        ExceptionDto exception = new ExceptionDto("Unable to find dev.mani.productservice.models.Product with id " + id,
                HttpStatus.NOT_FOUND);

        mockMvc.perform(get("/products/" + id.toString()))
                .andExpect(status().is(404));
//                .andExpect(content().string(objectMapper.writeValueAsString(exception)));
    }
}
