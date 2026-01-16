package com.example.personal_blog.services;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.personal_blog.dao.articleDao;
import com.example.personal_blog.dto.ArticleDTO;
import com.example.personal_blog.entities.article;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ArticleManagementServiceImpl implements ArticleManagementService {

    private final articleDao articleDao;
    private final ArticleFileStorageService fileStorageService;

    /**
     * Converts article entity to DTO by reading file content
     */
    private ArticleDTO entityToDTO(article entity) throws IOException {
        ArticleDTO dto = fileStorageService.readArticleFromFile(entity.getFilePath());
        dto.setId(entity.getId());
        dto.setImage(entity.getImage());
        dto.setCreatedDate(entity.getCreatedDate());
        dto.setUpdatedDate(entity.getUpdatedDate());
        return dto;
    }

    /**
     * Converts DTO to article entity (without file content)
     */
    private article dtoToEntity(ArticleDTO dto) {
        article entity = new article();
        entity.setId(dto.getId() != null ? dto.getId() : 0);
        entity.setFilePath(dto.getFilePath());
        entity.setImage(dto.getImage());
        entity.setCreatedDate(dto.getCreatedDate());
        entity.setUpdatedDate(dto.getUpdatedDate());
        return entity;
    }

    @Override
    public List<ArticleDTO> findAllByOrderByPublishedDateDesc() throws IOException {
        List<article> entities = articleDao.findAll();
        List<ArticleDTO> dtos = new ArrayList<>();

        // Convert all entities to DTOs and sort by published date
        for (article entity : entities) {
            dtos.add(entityToDTO(entity));
        }

        return dtos.stream()
                .sorted((a, b) -> b.getPublishedDate().compareTo(a.getPublishedDate()))
                .collect(Collectors.toList());
    }

    @Override
    public List<ArticleDTO> findAllArticles() throws IOException {
        List<article> entities = articleDao.findAll();
        List<ArticleDTO> dtos = new ArrayList<>();

        for (article entity : entities) {
            dtos.add(entityToDTO(entity));
        }

        return dtos;
    }

    @Override
    public List<ArticleDTO> findByTitleContaining(String keyword) throws IOException {
        List<ArticleDTO> allArticles = findAllArticles();

        return allArticles.stream()
                .filter(dto -> dto.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<ArticleDTO> findByPublishedDateAfter(LocalDate date) throws IOException {
        List<ArticleDTO> allArticles = findAllArticles();

        return allArticles.stream()
                .filter(dto -> dto.getPublishedDate().isAfter(date))
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByTitle(String title) throws IOException {
        List<ArticleDTO> allArticles = findAllArticles();

        return allArticles.stream()
                .anyMatch(dto -> dto.getTitle().equalsIgnoreCase(title));
    }

    @Override
    public ArticleDTO findById(int id) throws IOException {
        article entity = articleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found with id: " + id));

        return entityToDTO(entity);
    }

    @Override
    @Transactional
    public ArticleDTO save(ArticleDTO articleDTO) throws IOException {
        // First, save the entity to get an ID
        article entity = new article();
        entity.setImage(articleDTO.getImage());

        // Save entity first to generate ID
        article savedEntity = articleDao.save(entity);

        // Generate file path using the ID
        String filePath = fileStorageService.generateFilePath(savedEntity.getId());
        savedEntity.setFilePath(filePath);

        // Update the DTO with the file path
        articleDTO.setId(savedEntity.getId());
        articleDTO.setFilePath(filePath);

        // Write article content to file
        fileStorageService.writeArticleToFile(articleDTO);

        // Update entity with file path
        savedEntity = articleDao.save(savedEntity);

        // Return the complete DTO
        return entityToDTO(savedEntity);
    }

    @Override
    @Transactional
    public ArticleDTO update(ArticleDTO articleDTO) throws IOException {
        // Get existing entity
        article entity = articleDao.findById(articleDTO.getId())
                .orElseThrow(() -> new RuntimeException("Article not found with id: " + articleDTO.getId()));

        // Update entity fields
        entity.setImage(articleDTO.getImage());

        // Ensure file path is set
        if (articleDTO.getFilePath() == null || articleDTO.getFilePath().isEmpty()) {
            articleDTO.setFilePath(fileStorageService.generateFilePath(articleDTO.getId()));
            entity.setFilePath(articleDTO.getFilePath());
        }

        // Write updated content to file
        fileStorageService.writeArticleToFile(articleDTO);

        // Save entity
        article updatedEntity = articleDao.save(entity);

        // Return the complete DTO
        return entityToDTO(updatedEntity);
    }

    @Override
    @Transactional
    public void deleteById(int id) throws IOException {
        // Get the entity to find the file path
        article entity = articleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found with id: " + id));

        // Delete the file
        fileStorageService.deleteArticleFile(entity.getFilePath());

        // Delete the database record
        articleDao.deleteById(id);
    }
}
