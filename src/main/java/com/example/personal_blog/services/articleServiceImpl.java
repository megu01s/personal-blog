package com.example.personal_blog.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import com.example.personal_blog.dao.articleDao;
import com.example.personal_blog.entities.article;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class articleServiceImpl implements articleService {

    private final articleDao articleDao;

    @Override
    public List<article> findAllByOrderByPublishedDateDesc() {
        return articleDao.findAllByOrderByPublishedDateDesc();
    }

    @Override
    public List<article> findByTitleContainingOrderByPublishedDateDesc(String keyword) {
        return articleDao.findByTitleContainingOrderByPublishedDateDesc(keyword);
    }

    @Override
    public List<article> findByPublishedDateAfter(LocalDateTime date) {
        return articleDao.findByPublishedDateAfter(date);
    }

    @Override
    public boolean existsByTitle(String title) {
        return articleDao.existsByTitle(title);
    }

    @Override
    public List<article> findByTitle(String title) {
        return articleDao.findByTitle(title);
    }

    @Override
    public article save(article article) {
        return articleDao.save(article);
    }

    @Override
    public void delete(article article) {
        articleDao.delete(article);
    }

    @Override
    public article findById(int id) {
        return articleDao.findById(id).get();
    }

    @Override
    public article update(article article) {
        return articleDao.save(article);
    }

    @Override
    public List<article> findByTitleContaining(String keyword) {
        return articleDao.findByTitleContaining(keyword);
    }

    @Override
    public List<article> findAllArticle() {
        return articleDao.findAll();
    }
    

}
