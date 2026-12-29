// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Article;

import java.util.List;
import java.util.Optional;

/**
 * Data access for wiki articles.
 */
public interface ArticleRepository {

    List<Article> findAll();

    Optional<Article> findById(Long id);

    List<Article> findByCategoryId(Long categoryId);

    Article save(Article article);

    void deleteById(Long id);

    long count();
}
