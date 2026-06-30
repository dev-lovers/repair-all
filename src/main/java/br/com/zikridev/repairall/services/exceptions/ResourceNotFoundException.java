package br.com.zikridev.repairall.services.exceptions;

import jakarta.persistence.EntityNotFoundException;

public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message, EntityNotFoundException e) {
        super(message + ": " + e.getMessage());
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }
    
}