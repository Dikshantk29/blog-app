// Defines the package for specification-related classes
package com.dikshant.blog_api.specification;

// Imports the Article entity (JPA model)
import com.dikshant.blog_api.model.Article;

// Import for building dynamic JPA queries (Criteria API)
import org.springframework.data.jpa.domain.Specification;

// Import for date-time filtering
import java.time.LocalDateTime;

// Specification class for building dynamic Article queries
public class ArticleSpecification {

    // Static method to filter articles by tag (partial match)
    public static Specification<Article> hasTag(String tag){

        // Returns a Specification using a lambda expression
        return (root, query, creatiaBuilder) ->

                // Creates SQL: WHERE tags LIKE %tag%
                creatiaBuilder.like(root.get("tags"), "%"+tag+"%");
    }

    // Static method to filter articles between two createdAt dates
    public static Specification<Article> createdBetween(
            LocalDateTime start,   // Start date
            LocalDateTime end      // End date
    ){

        // Creates SQL: WHERE createdAt BETWEEN start AND end
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.between(root.get("createdAt"), start, end);
    }
}
