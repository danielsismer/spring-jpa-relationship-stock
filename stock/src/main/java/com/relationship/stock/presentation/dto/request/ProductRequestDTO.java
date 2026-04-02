package com.relationship.stock.presentation.dto.request;

public record ProductRequestDTO (
        String name,
        double price,
        Long category_id
){
}
