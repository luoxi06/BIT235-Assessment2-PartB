// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.service.impl;

import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.exception.ResourceNotFoundException;
import com.mpoly.wiki.model.Article;
import com.mpoly.wiki.model.Category;
import com.mpoly.wiki.repository.ArticleRepository;
import com.mpoly.wiki.repository.CategoryRepository;
import com.mpoly.wiki.service.ArticleService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Article rules and validation. Both the create and the update go through the
 * same validate() method, so a bad title or an empty category is never saved.
 */
@Service
public class ArticleServiceImpl implements ArticleService {

    private static final int TITLE_MAX = 120;
    private static final int BODY_MIN = 20;
    private static final int BODY_MAX = 5000;

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public ArticleServiceImpl(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Article> findAll() {
        return articleRepository.findAll();
    }

    @Override
    public List<Article> findRecent(int limit) {
        List<Article> all = articleRepository.findAll();
        return all.size() <= limit ? all : all.subList(0, limit);
    }

    @Override
    public List<Article> findByCategory(Long categoryId) {
        return articleRepository.findByCategoryId(categoryId);
    }

    @Override
    public Article findById(Long id) throws ResourceNotFoundException {
        return articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article " + id + " was not found."));
    }

    @Override
    public long countByCategory(Long categoryId) {
        return articleRepository.findByCategoryId(categoryId).size();
    }

    @Override
    public Article create(String title, String body, Long categoryId) throws InvalidInputException {
        Category category = validate(title, body, categoryId);
        Article article = new Article(null, title.trim(), body.trim(), LocalDate.now(), category);
        return articleRepository.save(article);
    }

    @Override
    public Article update(Long id, String title, String body, Long categoryId)
            throws InvalidInputException, ResourceNotFoundException {
        Article article = findById(id);
        Category category = validate(title, body, categoryId);
        article.setTitle(title.trim());
        article.setBody(body.trim());
        article.setCategory(category);
        // The created date is not changed by an edit.
        return articleRepository.save(article);
    }

    @Override
    public void delete(Long id) {
        articleRepository.deleteById(id);
    }

    /**
     * Checks the three fields and returns the chosen category.
     */
    private Category validate(String title, String body, Long categoryId) throws InvalidInputException {
        String cleanTitle = (title == null) ? "" : title.trim();
        String cleanBody = (body == null) ? "" : body.trim();

        if (cleanTitle.isEmpty()) {
            throw new InvalidInputException("Please enter a title for the article.");
        }
        if (cleanTitle.length() > TITLE_MAX) {
            throw new InvalidInputException("The title must be " + TITLE_MAX + " characters or fewer.");
        }
        if (cleanBody.isEmpty()) {
            throw new InvalidInputException("Please enter the article text.");
        }
        if (cleanBody.length() < BODY_MIN) {
            throw new InvalidInputException("The article text must be at least " + BODY_MIN + " characters long.");
        }
        if (cleanBody.length() > BODY_MAX) {
            throw new InvalidInputException("The article text must be " + BODY_MAX + " characters or fewer.");
        }
        if (categoryId == null) {
            throw new InvalidInputException("Please choose a category for the article.");
        }
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new InvalidInputException("Please choose a category for the article."));
    }
}
