package com.petshop.exception;

public class DuplicateOwnerException extends RuntimeException {
    public DuplicateOwnerException(String message) {
        super(message);
    }
}
