package com.ksp.platform.controller;

import com.ksp.platform.dto.ArticleDto;
import com.ksp.platform.dto.ArticleRequest;
import com.ksp.platform.security.CustomUserDetails;
import com.ksp.platform.service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @PostMapping
    public ResponseEntity<ArticleDto> createArticle(@Valid @RequestBody ArticleRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(articleService.createArticle(request, userDetails.getId()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArticleDto> updateArticle(@PathVariable Long id,
            @Valid @RequestBody ArticleRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(articleService.updateArticle(id, request, userDetails.getId()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        articleService.deleteArticle(id, userDetails.getId());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArticleDto> getArticleById(@PathVariable Long id) {
        return ResponseEntity.ok(articleService.getArticleById(id));
    }

    @GetMapping
    public ResponseEntity<List<ArticleDto>> getAllArticles(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category) {

        if ((keyword != null && !keyword.isEmpty()) || (category != null && !category.isEmpty())) {
            return ResponseEntity.ok(articleService.searchArticles(keyword, category));
        }
        return ResponseEntity.ok(articleService.getAllArticles());
    }

    @GetMapping("/my")
    public ResponseEntity<List<ArticleDto>> getMyArticles(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(articleService.getMyArticles(userDetails.getId()));
    }
}
