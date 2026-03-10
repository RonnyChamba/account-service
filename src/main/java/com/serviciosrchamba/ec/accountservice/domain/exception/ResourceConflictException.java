package com.serviciosrchamba.ec.accountservice.domain.exception;

public class ResourceConflictException extends RuntimeException {

    public ResourceConflictException(String message) {
        super(message);
    }
}
