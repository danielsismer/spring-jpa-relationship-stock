package com.relationship.stock.application.mapper;

import com.relationship.stock.domain.entity.Category;
import com.relationship.stock.presentation.controller.CategoryController;
import com.relationship.stock.presentation.dto.request.CategoryRequestDTO;
import com.relationship.stock.presentation.dto.response.CategoryResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO categoryRequestDTO){
        return new Category(
                categoryRequestDTO.nome()
        );
    }

    public CategoryResponseDTO toResponse(Category category){
        return new CategoryResponseDTO(
                category.getId(),
                category.getNome(),
                category.getProducts()
        );
    }

}
