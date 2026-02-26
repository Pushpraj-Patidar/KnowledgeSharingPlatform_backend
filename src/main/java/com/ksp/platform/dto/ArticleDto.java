package com.ksp.platform.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class ArticleDto {
    private Long id;
    private String title;
    private String content;
    private String summary;
    private String category;
    private String authorName;
    private Long authorId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Set<String> tags;
}
