// Package for DTO (Data Transfer Object) classes
package com.dikshant.blog_api.dto;

// Import Article entity
import com.dikshant.blog_api.model.Article;

// Lombok annotation to generate getters, setters, toString, etc.
import lombok.Builder;
import lombok.Data;

// Java List collection
import java.util.List;


// Generates:
// - getters
// - setters
// - toString()
// - equals() / hashCode()
@Data

// Enables Builder pattern (ArticleResponse.builder())
@Builder
public class ArticleResponse {

    // List of articles returned in current page
    private List<Article> content;

    // Current page number (0-based index)
    private int pageNumber;

    // Number of records per page
    private int pageSize;

    // Total number of records in database
    private long totalElements;

    // Total number of pages
    private int totalPages;

    // Indicates if this is the last page
    private boolean last;
}
