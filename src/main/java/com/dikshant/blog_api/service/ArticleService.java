// Defines the package for service layer classes
package com.dikshant.blog_api.service;

// Import DTO used for creating/updating Article
import com.dikshant.blog_api.dto.ArticleRequest;

// Import DTO used for returning paginated/filter response
import com.dikshant.blog_api.dto.ArticleResponse;

// Import Article entity
import com.dikshant.blog_api.model.Article;

// Import Java List collection
import java.util.List;


// Service layer interface for Article business logic
public interface ArticleService {

    // Creates a new Article using request DTO
    Article createArticle(ArticleRequest article);


//    // Old version (commented out) – pagination + sorting only
//    ArticleResponse getAllArticles(
//            int page,
//            int size,
//            String sortBy,
//            String direction);


    // Gets paginated, sorted, and filtered list of articles
    ArticleResponse getAllArticles(
            int page,          // Page number
            int size,          // Page size (records per page)
            String sortBy,     // Field to sort by
            String direction,  // ASC or DESC
            String tag,        // Filter by tag
            String startDate,  // Filter start date
            String endDate);   // Filter end date


    // Fetch single article by its ID
    Article getArticleById(Long id);

    // Update article by ID using request DTO
    Article updateArticle(Long id, ArticleRequest article);

    // Delete article by ID and return status message
    String deleteArticle(Long id);

    // Find articles by tag (simple query method)
    List<Article> findByTags(String tag);

}
