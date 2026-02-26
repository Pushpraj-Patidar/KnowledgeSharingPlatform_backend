package com.ksp.platform.repository;

import com.ksp.platform.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    List<Article> findByCategory(String category);

    @Query("SELECT DISTINCT a FROM Article a LEFT JOIN a.tags t WHERE " +
            "(:keyword IS NULL OR a.title LIKE :keyword OR " +
            "a.content LIKE :keyword OR " +
            "t.name LIKE :keyword) " +
            "AND (:category IS NULL OR :category = '' OR a.category = :category)")
    List<Article> searchArticles(@Param("keyword") String keyword, @Param("category") String category);

    List<Article> findByAuthorId(Long authorId);
}
