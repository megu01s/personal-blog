package com.example.personal_blog.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.personal_blog.entities.article;

/**
 * Repository for article entity
 * Now that article content is stored in files, this only handles basic CRUD operations
 * All searching, filtering, and sorting is done in ArticleManagementService by reading files
 */
@Repository
public interface articleDao extends JpaRepository<article, Integer> {
    // JpaRepository provides all basic CRUD operations:
    // - findAll()
    // - findById(Integer id)
    // - save(article)
    // - deleteById(Integer id)
    // - etc.

    // No custom query methods needed since title, publishedDate, etc. are now in files
}
