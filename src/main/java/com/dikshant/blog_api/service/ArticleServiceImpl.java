// Package for service layer classes
package com.dikshant.blog_api.service;

// Import DTOs
import com.dikshant.blog_api.dto.ArticleRequest;
import com.dikshant.blog_api.dto.ArticleResponse;

// Custom exception for not found cases
import com.dikshant.blog_api.exception.ResourceNotFoundException;

// Import entity
import com.dikshant.blog_api.model.Article;

// Repository for DB operations
import com.dikshant.blog_api.repository.ArticleRepository;

// Specification class for dynamic filters
import com.dikshant.blog_api.specification.ArticleSpecification;

// Pagination & sorting classes
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

// Used for dynamic query building
import org.springframework.data.jpa.domain.Specification;

// Marks this class as a Spring service bean
import org.springframework.stereotype.Service;

// Date-time handling
import java.time.LocalDateTime;

// Java List
import java.util.List;


// Marks this as a Spring-managed service component
@Service
public class ArticleServiceImpl implements ArticleService {

    // Repository dependency (database layer)
    private final ArticleRepository repository;

    // Constructor injection (recommended DI method)
    public ArticleServiceImpl(ArticleRepository repository) {
        this.repository = repository;
    }

    // Create a new article
    @Override
    public Article createArticle(ArticleRequest request) {

        // Create new entity object
        Article article = new Article();

        // Map DTO fields to entity
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        article.setAuthor(request.getAuthor());
        article.setTags(request.getTags());

        // Set current timestamp
        article.setCreatedAt(LocalDateTime.now());

        // Save to database
        return repository.save(article);
    }


    @Override
    public ArticleResponse getAllArticles(
            int page,
            int size,
            String sortBy,
            String direction,
            String tag,
            String startDate,
            String endDate) {

        // -----------------------------------------
        // 1️⃣ Create Sorting Object (ASC / DESC)
        // -----------------------------------------
        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        // -----------------------------------------
        // 2️⃣ Create Pageable Object (Pagination + Sorting)
        // -----------------------------------------
        Pageable pageable = PageRequest.of(page, size, sort);

        // -----------------------------------------
        // 3️⃣ Initialize Specification (Dynamic Filters)
        //    Start with null (means no filters yet)
        // -----------------------------------------
        Specification<Article> spec = null;

        // -----------------------------------------
        // 4️⃣ Apply Tag Filter (if provided)
        // -----------------------------------------
        if (tag != null && !tag.isEmpty()) {

            // Create tag specification
            Specification<Article> tagSpec =
                    ArticleSpecification.hasTag(tag);

            // Assign to spec
            spec = tagSpec;
        }

        // -----------------------------------------
        // 5️⃣ Apply Date Range Filter (if provided)
        // -----------------------------------------
        if (startDate != null && endDate != null) {

            // Convert String date to LocalDateTime
            LocalDateTime start =
                    LocalDateTime.parse(startDate + "T00:00:00");

            LocalDateTime end =
                    LocalDateTime.parse(endDate + "T23:59:59");

            // Create date specification
            Specification<Article> dateSpec =
                    ArticleSpecification.createdBetween(start, end);

            // Combine with existing spec (if any)
            spec = (spec == null) ? dateSpec : spec.and(dateSpec);
        }

        // -----------------------------------------
        // 6️⃣ Fetch Data from Database
        //    If no filters → simple pagination
        //    If filters exist → apply specification
        // -----------------------------------------
        Page<Article> articlePage;

        if (spec == null) {
            // No filters applied
            articlePage = repository.findAll(pageable);
        } else {
            // Apply filters + pagination
            articlePage = repository.findAll(spec, pageable);
        }

        // -----------------------------------------
        // 7️⃣ Build Custom Response DTO
        // -----------------------------------------
        return ArticleResponse.builder()
                .content(articlePage.getContent())           // List of articles
                .pageNumber(articlePage.getNumber())         // Current page index
                .pageSize(articlePage.getSize())             // Size per page
                .totalElements(articlePage.getTotalElements()) // Total records count
                .totalPages(articlePage.getTotalPages())     // Total pages
                .last(articlePage.isLast())                  // Is last page?
                .build();
    }


    // Get article by ID
    @Override
    public Article getArticleById(Long id) {

        // Find article or throw exception if not found
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Article not found with id " + id));
    }


    // Update existing article
    @Override
    public Article updateArticle(Long id, ArticleRequest request) {

        // Fetch existing article (throws if not found)
        Article article = getArticleById(id);

        // Update fields
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        article.setAuthor(request.getAuthor());
        article.setTags(request.getTags());

        // Save updated entity
        return repository.save(article);
    }


    // Delete article by ID
    @Override
    public String deleteArticle(Long id) {

        // Delete from DB
        repository.deleteById(id);

        // Return confirmation message
        return "Article deleted successfully";
    }


    // Find articles by tag (direct repository method)
    @Override
    public List<Article> findByTags(String tag) {
        return repository.findByTags(tag);
    }

}
