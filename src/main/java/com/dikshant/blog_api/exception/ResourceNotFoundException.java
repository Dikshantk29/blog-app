// Package for custom exception classes
package com.dikshant.blog_api.exception;


// Custom exception class
// Extends RuntimeException (unchecked exception)
public class ResourceNotFoundException extends RuntimeException {

    // Constructor that accepts custom error message
    public ResourceNotFoundException(String message){

        // Pass message to parent RuntimeException class
        super(message);
    }
}
