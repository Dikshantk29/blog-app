// Root package of the Spring Boot application
package com.dikshant.blog_api;

// Starts Spring Boot application
import org.springframework.boot.SpringApplication;

// Enables auto-configuration, component scanning, configuration support
import org.springframework.boot.autoconfigure.SpringBootApplication;


// Main Spring Boot application class
@SpringBootApplication
public class BlogApiApplication {

    // Entry point of the Java application
    public static void main(String[] args) {

        // Bootstraps and launches Spring application context
        SpringApplication.run(BlogApiApplication.class, args);
    }

}
