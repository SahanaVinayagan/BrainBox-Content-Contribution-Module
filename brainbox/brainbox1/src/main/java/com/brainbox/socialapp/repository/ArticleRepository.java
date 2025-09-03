package com.brainbox.socialapp.repository;

import com.brainbox.socialapp.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

    // Custom query to search articles by title (case-insensitive and partial match)
    List<Article> findByTitleContainingIgnoreCase(String title);
}

