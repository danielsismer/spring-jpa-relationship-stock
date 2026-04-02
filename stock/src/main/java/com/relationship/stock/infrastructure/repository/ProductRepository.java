package com.relationship.stock.infrastructure.repository;

import com.relationship.stock.domain.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    List<Product> findByCategoriaId(Long categoriaId);
    Optional<Product> findByCategoryName(String categoryName);

}
