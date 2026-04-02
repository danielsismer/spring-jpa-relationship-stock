package com.relationship.stock.application.mapper;

import com.relationship.stock.domain.entity.Product;
import com.relationship.stock.presentation.dto.request.ProductRequestDTO;
import com.relationship.stock.presentation.dto.response.ProductResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequestDTO productRequestDTO){
        return new Product(
                productRequestDTO.name(),
                productRequestDTO.price()
        );
    }

    public ProductResponseDTO toResponse(Product product){
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getCategory().getNome()
        );
    }
}
