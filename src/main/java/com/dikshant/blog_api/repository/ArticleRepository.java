// Defines the package this interface belongs to
package com.dikshant.blog_api.repository;

// Imports the Article entity (JPA model)
import com.dikshant.blog_api.model.Article;

// Provides basic CRUD operations (save, find, delete, etc.)
import org.springframework.data.jpa.repository.JpaRepository;

// Adds support for dynamic query construction using Specifications
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

// Java List collection
import java.util.List;


// Old version of repository (commented out)
// public interface ArticleRepository extends JpaRepository<Article, Long> {
//
//     // Custom method to find articles by tag
//     List<Article> findByTags(String tag);
//
// }


// Declares a repository interface for Article entity
public interface ArticleRepository

        // Inherits CRUD operations for Article with Long as ID type
        extends JpaRepository<Article, Long>,

        // Enables dynamic filtering using JPA Specifications
        JpaSpecificationExecutor<Article> {

    // Custom query method:
    // Automatically generates query to find Articles by "tags" field
    List<Article> findByTags(String tag);
}
