package com.eduthub.eduthub_backend.exceptions;

public class ResourceNotFoundExceptions extends RuntimeException {
    public ResourceNotFoundExceptions(String resource, String field, String error) {
        super(String.format("%s not found with %s:%s", resource, field, error));
    }
}