package com.relationship.stock.application.service;

import com.relationship.stock.application.mapper.ProductMapper;
import com.relationship.stock.domain.entity.Category;
import com.relationship.stock.domain.entity.Product;
import com.relationship.stock.domain.exception.CategoryNotFound;
import com.relationship.stock.domain.exception.ProductNotFound;
import com.relationship.stock.infrastructure.repository.CategoryRepository;
import com.relationship.stock.infrastructure.repository.ProductRepository;
import com.relationship.stock.infrastructure.specification.ProductSpec;
import com.relationship.stock.presentation.dto.filter.ProductFilter;
import com.relationship.stock.presentation.dto.request.ProductRequestDTO;
import com.relationship.stock.presentation.dto.response.ProductResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductMapper mapper;
    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;

    public ProductResponseDTO save(ProductRequestDTO productRequestDTO) {
        Category category = categoryRepository.findById(productRequestDTO.category_id())
                .orElseThrow(CategoryNotFound::new);

        Product product = mapper.toEntity(productRequestDTO);

        product.setCategory(category);

        return mapper.toResponse(repository.save(product));
    }

    public List<ProductResponseDTO> findAll(ProductFilter filter) {
        return repository.findAll(ProductSpec.filter(filter))
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ProductResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(ProductNotFound::new);
    }

    public ProductResponseDTO update(Long id, ProductRequestDTO productRequestDTO) {
        Product product = repository.findById(id)
                .orElseThrow(ProductNotFound::new);

        Category category = categoryRepository.findById(productRequestDTO.category_id())
                .orElseThrow(CategoryNotFound::new);

        product.setCategory(category);
        product.setName(productRequestDTO.name());
        product.setPrice(productRequestDTO.price());

        return mapper.toResponse(repository.save(product));
    }

    public void delete(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(ProductNotFound::new);

        repository.delete(product);
    }

    public List<ProductResponseDTO> filterByCategoryId(Long categoryId) {
        return repository.findByCategoriaId(categoryId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<ProductResponseDTO> findByCategoryName(String name) {
        return repository.findByCategoryName(name)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
