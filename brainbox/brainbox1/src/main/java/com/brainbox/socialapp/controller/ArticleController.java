package com.brainbox.socialapp.controller;

import com.brainbox.socialapp.model.Article;
import com.brainbox.socialapp.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/articles")
@CrossOrigin(origins = "*") // allow all origins for frontend testing; restrict in production
public class ArticleController {

    @Autowired
    private ArticleRepository articleRepository;

    // 1. Get all articles
    @GetMapping
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    // 2. Get article by ID
    @GetMapping("/{id}")
    public Article getArticleById(@PathVariable Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found with ID: " + id));
    }

    // 3. Search by title (case insensitive, partial match)
    @GetMapping("/search")
    public List<Article> searchArticlesByTitle(@RequestParam String title) {
        return articleRepository.findByTitleContainingIgnoreCase(title);
    }



    // 4. Create a new article
    @PostMapping
    public Article createArticle(@RequestBody Article article) {
        return articleRepository.save(article);
    }

    // 5. Update article by ID
    @PutMapping("/{id}")
    public Article updateArticle(@PathVariable Long id, @RequestBody Article updatedArticle) {
        Optional<Article> optionalArticle = articleRepository.findById(id);
        if (optionalArticle.isPresent()) {
            Article article = optionalArticle.get();
            article.setTitle(updatedArticle.getTitle());
            article.setContent(updatedArticle.getContent());
            article.setAuthor(updatedArticle.getAuthor());
            article.setEdited(true);
            return articleRepository.save(article);
        } else {
            throw new RuntimeException("Article not found with ID: " + id);
        }
    }

    // 6. Delete article by ID
    @DeleteMapping("/{id}")
    public String deleteArticle(@PathVariable Long id) {
        if (articleRepository.existsById(id)) {
            articleRepository.deleteById(id);
            return "Article deleted successfully.";
        } else {
            return "Article not found.";
        }
    }
}
