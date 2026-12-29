// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.service;

import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.exception.ResourceNotFoundException;
import com.mpoly.wiki.model.Article;

import java.util.List;

/**
 * Business rules for wiki articles: reading, previews and the admin CRUD
 * operations (create, update, delete).
 */
public interface ArticleService {

    List<Article> findAll();

    List<Article> findRecent(int limit);

    List<Article> findByCategory(Long categoryId);

    Article findById(Long id) throws ResourceNotFoundException;

    long countByCategory(Long categoryId);

    Article create(String title, String body, Long categoryId) throws InvalidInputException;

    Article update(Long id, String title, String body, Long categoryId)
            throws InvalidInputException, ResourceNotFoundException;

    void delete(Long id);
}
