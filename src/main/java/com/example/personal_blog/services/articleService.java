package com.example.personal_blog.services;

import java.time.LocalDate;
import java.util.List;

import com.example.personal_blog.entities.article;

public interface articleService {

    List<article> findAllByOrderByPublishedDateDesc();

    List<article> findAllArticle();

    List<article> findByTitleContainingOrderByPublishedDateDesc(String keyword);

    List<article> findByPublishedDateAfter(LocalDate date);

    boolean existsByTitle(String title);

    List<article> findByTitle(String title);

    article save(article article);

    void deleteById(int id);

    article findById(int id);

    article update(article article);

    List<article> findByTitleContaining(String keyword);

}
