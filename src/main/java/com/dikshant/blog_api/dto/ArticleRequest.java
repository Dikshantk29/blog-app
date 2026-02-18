// Package for DTO classes
package com.dikshant.blog_api.dto;

// Validation annotations
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

// Lombok annotation to generate getters/setters
import lombok.Data;

import java.util.List;


// Generates getters, setters, toString, equals, hashCode
@Data
public class ArticleRequest {

    // Must not be null or blank (no empty or whitespace)
    @NotBlank(message = "Title cannot be empty")

    // Title length must be between 5 and 100 characters
    @Size(min = 5, max = 100)
    private String title;

    // Must not be null or blank
    @NotBlank(message =  "Content cannot be empty")
    private String content;

    // Must not be null or blank
    @NotBlank(message = "Author is required")
    private String author;

    // List must not be null or empty
    @NotEmpty(message = "At least one tag is required")
    private List<String> tags;
}
