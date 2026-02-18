// Package for exception-related classes
package com.dikshant.blog_api.exception;

// Java date-time class
import java.time.LocalDateTime;

// Lombok annotation to create getters, setters, toString, equals, hashCode
import lombok.Data;

// Lombok annotation to enable Builder pattern
import lombok.Builder;


// Generates boilerplate code:
// - getters
// - setters
// - toString()
// - equals() and hashCode()
@Data

// Enables ErrorResponse.builder() pattern
@Builder
public class ErrorResponse {

    // Date/time when the error occurred
    private LocalDateTime timestamp;

    // HTTP status code (e.g., 404, 500)
    private int status;

    // Short error type (e.g., "NOT_FOUND")
    private String error;

    // Detailed error message
    private String message;

    // Request path that caused the error
    private String path;
}
