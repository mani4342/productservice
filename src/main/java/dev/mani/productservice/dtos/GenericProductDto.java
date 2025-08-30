package dev.mani.productservice.dtos;

import dev.mani.productservice.models.Category;
import lombok.Data;

import java.util.UUID;

@Data
public class GenericProductDto {
    private UUID id;
    private String title;
    private double price;
    private String category;
    private String description;
    private String image;
}
