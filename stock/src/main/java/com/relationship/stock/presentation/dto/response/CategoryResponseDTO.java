package com.relationship.stock.presentation.dto.response;

import com.relationship.stock.domain.entity.Product;

import java.util.List;

public record CategoryResponseDTO(
        Long id,
        String nome,
        List<Product> productList
) {
}
