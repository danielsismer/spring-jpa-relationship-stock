package com.relationship.stock.infrastructure.specification;

import com.relationship.stock.domain.entity.Product;
import com.relationship.stock.presentation.dto.filter.ProductFilter;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpec {

    public static Specification<Product> filter(ProductFilter filter){
        return Specification
                .where(filterName(filter.name()))
                .and(filterId(filter.id()));
    }

    public static Specification<Product> filterName(String name){
        return (root, query, criteriaBuilder) -> {
            if (name == null || name.isBlank()) return null;
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%"+name+"%");
        };
    }

    public static Specification<Product> filterId(Long id){
        return (root, query, criteriaBuilder) -> {
            if (id == null) return null;
            return criteriaBuilder.equal(criteriaBuilder.lower(root.get("id")), id);
        };
    }
}
