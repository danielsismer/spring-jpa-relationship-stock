package com.relationship.stock.presentation.dto.response;

public record ProductResponseDTO (
        Long id,
        String name,
        double price,
        String category_name
){
}
