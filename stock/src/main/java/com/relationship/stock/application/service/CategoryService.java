package com.relationship.stock.application.service;

import com.relationship.stock.application.mapper.CategoryMapper;
import com.relationship.stock.domain.entity.Category;
import com.relationship.stock.domain.exception.CategoryNotFound;
import com.relationship.stock.infrastructure.repository.CategoryRepository;
import com.relationship.stock.presentation.dto.request.CategoryRequestDTO;
import com.relationship.stock.presentation.dto.response.CategoryResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper mapper;
    private final CategoryRepository repository;

    public CategoryResponseDTO save(CategoryRequestDTO category) {
        return mapper.toResponse(repository.save(mapper.toEntity(category)));
    }

    public List<CategoryResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public CategoryResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(CategoryNotFound::new);
    }

    public CategoryResponseDTO update(CategoryRequestDTO categoryRequestDTO, Long id) {
        Category category = repository.findById(id)
                .orElseThrow(CategoryNotFound::new);

        category.setNome(category.getNome());

        return mapper.toResponse(repository.save(category));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
