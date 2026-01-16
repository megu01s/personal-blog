package com.example.personal_blog.services;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import com.example.personal_blog.dto.ArticleDTO;

/**
 * Service for managing articles with file-based storage
 * Combines database metadata with file content
 */
public interface ArticleManagementService {

    /**
     * Get all articles ordered by published date descending
     */
    List<ArticleDTO> findAllByOrderByPublishedDateDesc() throws IOException;

    /**
     * Get all articles
     */
    List<ArticleDTO> findAllArticles() throws IOException;

    /**
     * Search articles by title keyword
     */
    List<ArticleDTO> findByTitleContaining(String keyword) throws IOException;

    /**
     * Find articles published after a certain date
     */
    List<ArticleDTO> findByPublishedDateAfter(LocalDate date) throws IOException;

    /**
     * Check if article with title exists
     */
    boolean existsByTitle(String title) throws IOException;

    /**
     * Find article by ID
     */
    ArticleDTO findById(int id) throws IOException;

    /**
     * Save a new article (creates both database record and file)
     */
    ArticleDTO save(ArticleDTO articleDTO) throws IOException;

    /**
     * Update an existing article (updates both database and file)
     */
    ArticleDTO update(ArticleDTO articleDTO) throws IOException;

    /**
     * Delete an article by ID (removes both database record and file)
     */
    void deleteById(int id) throws IOException;
}
