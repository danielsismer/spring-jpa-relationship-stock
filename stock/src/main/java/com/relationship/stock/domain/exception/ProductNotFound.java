package com.relationship.stock.domain.exception;

public class ProductNotFound extends RuntimeException {
    public ProductNotFound() {
        super("Product Not Found.");
    }
}
