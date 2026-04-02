package com.relationship.stock.domain.exception;

public class CategoryNotFound extends RuntimeException{
    public CategoryNotFound(){
        super("Category Not Found.");
    }
}
