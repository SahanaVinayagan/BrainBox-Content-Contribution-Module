package com.brainbox.socialapp.controller;

import com.brainbox.socialapp.model.Article;
import com.brainbox.socialapp.model.Comment;
import com.brainbox.socialapp.repository.ArticleRepository;
import com.brainbox.socialapp.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private ArticleRepository articleRepository;

    // ➤ Get all comments for a specific article
    @GetMapping("/article/{articleId}")
    public ResponseEntity<List<Comment>> getCommentsByArticle(@PathVariable Long articleId) {
        Optional<Article> article = articleRepository.findById(articleId);
        if (article.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<Comment> comments = commentRepository.findByArticleId(articleId);
        return ResponseEntity.ok(comments);
    }

    // ➤ Add a comment to a specific article
    @PostMapping("/article/{articleId}")
    public ResponseEntity<Comment> addCommentToArticle(
            @PathVariable Long articleId,
            @RequestBody Comment commentRequest) {

        Optional<Article> articleOpt = articleRepository.findById(articleId);
        if (articleOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Article article = articleOpt.get();

        Comment comment = new Comment();
        comment.setCommenter(commentRequest.getCommenter());
        comment.setContent(commentRequest.getContent());  // ✅ updated to use `content`
        comment.setArticle(article);
        comment.setCommentedAt(commentRequest.getCommentedAt() != null
                ? commentRequest.getCommentedAt()
                : java.time.LocalDateTime.now());

        Comment savedComment = commentRepository.save(comment);
        return ResponseEntity.ok(savedComment);
    }

    // ➤ Get all comments (optional utility)
    @GetMapping
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }
}
