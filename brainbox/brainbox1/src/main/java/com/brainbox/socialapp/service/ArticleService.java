package com.brainbox.socialapp.service;
import com.brainbox.socialapp.model.Article;

import java.util.List;

public interface ArticleService {
    Article createArticle(Article article);
    List<Article> getAllArticles();
    Article updateArticle(Long id, Article article);
    void deleteArticle(Long id);
}
