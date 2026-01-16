package com.example.personal_blog.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for Article
 * Combines database metadata with file content
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArticleDTO {

    // From database (article entity)
    private Integer id;
    private String filePath;
    private String image;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    // From markdown file
    private String title;
    private String content;
    private String author;
    private String category;
    private LocalDate publishedDate;
}
