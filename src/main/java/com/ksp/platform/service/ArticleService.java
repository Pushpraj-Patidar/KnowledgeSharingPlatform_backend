package com.ksp.platform.service;

import com.ksp.platform.dto.ArticleDto;
import com.ksp.platform.dto.ArticleRequest;
import com.ksp.platform.entity.Article;
import com.ksp.platform.entity.Tag;
import com.ksp.platform.entity.User;
import com.ksp.platform.repository.ArticleRepository;
import com.ksp.platform.repository.TagRepository;
import com.ksp.platform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final TagRepository tagRepository;
    private final UserRepository userRepository;
    private final AiService aiService;

    @Transactional
    public ArticleDto createArticle(ArticleRequest request, Long authorId) {
        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));

        Set<Tag> tags = getOrCreateTags(request.getTags());

        // Auto-generate summary using AI Service
        String summary = aiService.generateSummary(request.getContent());

        Article article = Article.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .category(request.getCategory())
                .summary(summary)
                .author(author)
                .tags(tags)
                .build();

        return mapToDto(articleRepository.save(article));
    }

    @Transactional
    public ArticleDto updateArticle(Long id, ArticleRequest request, Long authorId) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));

        if (!article.getAuthor().getId().equals(authorId)) {
            throw new AccessDeniedException("You are not authorized to edit this article");
        }

        Set<Tag> tags = getOrCreateTags(request.getTags());

        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        article.setCategory(request.getCategory());
        article.setTags(tags);
        // We could regenerate summary here, or leave it as is. For now, we update it.
        article.setSummary(aiService.generateSummary(request.getContent()));

        return mapToDto(articleRepository.save(article));
    }

    @Transactional
    public void deleteArticle(Long id, Long authorId) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));

        if (!article.getAuthor().getId().equals(authorId)) {
            throw new AccessDeniedException("You are not authorized to delete this article");
        }

        articleRepository.delete(article);
    }

    @Transactional(readOnly = true)
    public ArticleDto getArticleById(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));
        return mapToDto(article);
    }

    @Transactional(readOnly = true)
    public List<ArticleDto> getAllArticles() {
        return articleRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ArticleDto> searchArticles(String keyword, String category) {
        String searchKeyword = (keyword == null || keyword.trim().isEmpty()) ? null
                : "%" + keyword.trim().toLowerCase() + "%";
        return articleRepository.searchArticles(searchKeyword, category).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ArticleDto> getMyArticles(Long authorId) {
        return articleRepository.findByAuthorId(authorId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private Set<Tag> getOrCreateTags(Set<String> tagNames) {
        Set<Tag> tags = new HashSet<>();
        if (tagNames != null && !tagNames.isEmpty()) {
            for (String name : tagNames) {
                Tag tag = tagRepository.findByName(name)
                        .orElseGet(() -> tagRepository.save(Tag.builder().name(name).build()));
                tags.add(tag);
            }
        }
        return tags;
    }

    private ArticleDto mapToDto(Article article) {
        ArticleDto dto = new ArticleDto();
        dto.setId(article.getId());
        dto.setTitle(article.getTitle());
        dto.setContent(article.getContent());
        dto.setSummary(article.getSummary());
        dto.setCategory(article.getCategory());
        dto.setAuthorName(article.getAuthor().getUsername());
        dto.setAuthorId(article.getAuthor().getId());
        dto.setCreatedAt(article.getCreatedAt());
        dto.setUpdatedAt(article.getUpdatedAt());
        dto.setTags(article.getTags().stream().map(Tag::getName).collect(Collectors.toSet()));
        return dto;
    }
}
