package com.dikshant.blog_api.exception;
// Defines the package for exception-related classes

import jakarta.servlet.http.HttpServletRequest;
// Used to get request details like URL path

import org.springframework.http.HttpStatus;
// Provides standard HTTP status codes (404, 400, 500, etc.)

import org.springframework.http.ResponseEntity;
// Used to return response body + HTTP status together

import org.springframework.web.bind.MethodArgumentNotValidException;
// Thrown when validation (@Valid) fails

import org.springframework.web.bind.annotation.*;
// Includes @RestControllerAdvice and @ExceptionHandler

import java.time.LocalDateTime;
// Used to store error timestamp

import java.util.stream.Collectors;
// Used to combine multiple validation errors into one message


@RestControllerAdvice
// Makes this class a GLOBAL exception handler for all controllers
public class GlobalExceptionHandler {


    // ==============================
    // 404 - Resource Not Found
    // ==============================

    @ExceptionHandler(ResourceNotFoundException.class)
    // This method handles ResourceNotFoundException
    public ResponseEntity<ErrorResponse> handleNotFound(
            ResourceNotFoundException ex,        // actual thrown exception
            HttpServletRequest request) {        // contains request details

        // Build structured error response
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())                    // current date & time
                .status(HttpStatus.NOT_FOUND.value())               // 404 status code
                .error("Not Found")                                  // short error title
                .message(ex.getMessage())                            // detailed message
                .path(request.getRequestURI())                       // URL that caused error
                .build();                                            // build object

        // Return error response with 404 status
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }



    // ==============================
    // 400 - Validation Error
    // ==============================

    @ExceptionHandler(MethodArgumentNotValidException.class)
    // This method handles validation errors from @Valid
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        // Extract field validation errors and combine into one message
        String message = ex.getBindingResult()     // get validation result
                .getFieldErrors()                  // get list of field errors
                .stream()                          // convert list to stream
                .map(error -> error.getField() + ": "
                        + error.getDefaultMessage()) // create readable message
                .collect(Collectors.joining(", "));   // join all errors with comma

        // Build structured error response
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())                     // time
                .status(HttpStatus.BAD_REQUEST.value())             // 400 status code
                .error("Validation Failed")                          // short title
                .message(message)                                    // combined message
                .path(request.getRequestURI())                       // request path
                .build();

        // Return 400 Bad Request response
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }



    // ==============================
    // 500 - Generic Exception
    // ==============================

    @ExceptionHandler(Exception.class)
    // Handles any other unhandled exception
    public ResponseEntity<ErrorResponse> handleGeneral(
            Exception ex,
            HttpServletRequest request) {

        // Build structured error response
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())                         // time
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())       // 500 status
                .error("Internal Server Error")                          // short title
                .message(ex.getMessage())                                 // actual message
                .path(request.getRequestURI())                            // URL path
                .build();

        // Return 500 response
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
