// Package for controller layer
package com.dikshant.blog_api.controller;

// Import DTOs
import com.dikshant.blog_api.dto.ArticleRequest;
import com.dikshant.blog_api.dto.ArticleResponse;

// Import entity
import com.dikshant.blog_api.model.Article;

// Import service layer
import com.dikshant.blog_api.service.ArticleService;

// Enables request body validation (@Valid)
import jakarta.validation.Valid;

// Dependency injection annotation
import org.springframework.beans.factory.annotation.Autowired;

// REST mapping annotations
import org.springframework.web.bind.annotation.*;

import java.util.List;


// Marks this class as REST controller (returns JSON responses)
@RestController

// Base URL for all endpoints in this controller
@RequestMapping("/api/articles")
public class ArticleController {

    // Injects ArticleService bean
    @Autowired
    private ArticleService articleService;


    // POST /api/articles
    // Creates a new article
    @PostMapping
    public Article createArticle(

            // Validates request body using annotations in DTO
            @Valid @RequestBody ArticleRequest article) {

        // Calls service layer to create article
        return articleService.createArticle(article);
    }


    // GET /api/articles
    // Returns paginated, sorted, filtered articles
    @GetMapping
    public ArticleResponse getAllArticles(

            // Pagination parameters
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,

            // Sorting parameters
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,

            // Optional filters
            @RequestParam(required = false) String tag,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        // Delegates logic to service layer
        return articleService.getAllArticles(
                page, size, sortBy, direction, tag, startDate, endDate);
    }


    // GET /api/articles/{id}
    // Fetch single article by ID
    @GetMapping("/{id}")
    public Article getArticleById(

            // Extracts ID from URL path
            @PathVariable Long id) {

        return articleService.getArticleById(id);
    }


    // PUT /api/articles/{id}
    // Updates article by ID
    @PutMapping("/{id}")
    public Article updateArticle(

            // Extract ID from URL
            @PathVariable Long id,

            // Validate request body
            @Valid @RequestBody ArticleRequest article) {

        return articleService.updateArticle(id, article);
    }


    // DELETE /api/articles/{id}
    // Deletes article by ID
    @DeleteMapping("/{id}")
    public String deleteArticle(

            // Extract ID from URL
            @PathVariable Long id) {

        articleService.deleteArticle(id);
        return "Article deleted successfully";
    }


    // GET /api/articles/search?tag=java
    // Searches articles by tag
    @GetMapping("/search")
    public List<Article> searchByTag(

            // Query parameter
            @RequestParam String tag) {

        return articleService.findByTags(tag);
    }

}
