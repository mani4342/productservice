package dev.mani.productservice.repositories;

import dev.mani.productservice.models.Category;
import dev.mani.productservice.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    @Override
    <S extends Product> S save(S entity);

    List<Product> findProductsByCategory_IdIn(List<UUID> uuids);
}
