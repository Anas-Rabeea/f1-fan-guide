package com.f1.f1_project.api.exception;


// throws when a service don't return  a resource or a record
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}