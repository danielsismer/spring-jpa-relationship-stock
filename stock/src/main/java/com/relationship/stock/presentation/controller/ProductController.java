package com.relationship.stock.presentation.controller;

import com.relationship.stock.application.service.ProductService;
import com.relationship.stock.presentation.dto.filter.ProductFilter;
import com.relationship.stock.presentation.dto.request.ProductRequestDTO;
import com.relationship.stock.presentation.dto.response.ProductResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping
    public ResponseEntity<ProductResponseDTO> save(@RequestBody @Valid ProductRequestDTO productRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(productRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> findAll(@ModelAttribute ProductFilter filter){
        return ResponseEntity
                .status(200)
                .body(service.findAll(filter));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> update(@RequestBody @Valid ProductRequestDTO productRequestDTO, @PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.update(id, productRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity
                .noContent()
                .build();
    }

    @GetMapping("/category/{category_id}")
    public ResponseEntity<List<ProductResponseDTO>> filterByCategoryId(@PathVariable Long category_id){
        return ResponseEntity
                .status(200)
                .body(service.filterByCategoryId(category_id));
    }

    @GetMapping("/search-by-category")
    public ResponseEntity<List<ProductResponseDTO>> filterByCategoryName(@RequestParam String name){
        return ResponseEntity
                .status(200)
                .body(service.findByCategoryName(name));
    }
}
