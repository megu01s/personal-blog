package com.example.personal_blog.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.personal_blog.entities.article;

@Repository
public interface articleDao extends JpaRepository<article, Integer> {
    List<article> findByTitle(String title);
    boolean existsByTitle(String title);

    // Find all articles, sorted by published date (newest first)
    List<article> findAllByOrderByPublishedDateDesc();

    // Find articles published after a certain date
    List<article> findByPublishedDateAfter(LocalDate date);

    // Find by title containing text (like search)
    List<article> findByTitleContaining(String keyword);

    // Combination: Find and sort
    List<article> findByTitleContainingOrderByPublishedDateDesc(String keyword);

}
