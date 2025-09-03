package com.brainbox.socialapp.service;

import com.brainbox.socialapp.model.Article;

import com.brainbox.socialapp.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleRepository articleRepository;

    @Override
    public Article createArticle(Article article) {
        return articleRepository.save(article);
    }

    @Override
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    @Override
    public Article updateArticle(Long id, Article article) {
        Article existing = articleRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setTitle(article.getTitle());
            existing.setContent(article.getContent());
            existing.setAuthor(article.getAuthor());
            return articleRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }
}
