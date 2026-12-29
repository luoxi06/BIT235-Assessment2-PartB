// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.service.impl;

import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.model.Article;
import com.mpoly.wiki.model.Category;
import com.mpoly.wiki.repository.InMemoryArticleRepository;
import com.mpoly.wiki.repository.InMemoryCategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for the article rules: create, update, delete, category filtering
 * and the preview text used on the home page.
 */
class ArticleServiceImplTest {

    private InMemoryArticleRepository articleRepository;
    private InMemoryCategoryRepository categoryRepository;
    private ArticleServiceImpl articleService;
    private Category history;

    @BeforeEach
    void setUp() {
        categoryRepository = new InMemoryCategoryRepository();
        articleRepository = new InMemoryArticleRepository(categoryRepository);
        articleService = new ArticleServiceImpl(articleRepository, categoryRepository);
        history = categoryRepository.findByName("History").orElseThrow();
    }

    @Test
    void aValidArticleIsCreatedWithAnIdAndTodaysDate() throws InvalidInputException {
        int before = articleService.findAll().size();

        Article created = articleService.create("The Silk Road",
                "The Silk Road was a network of trade routes connecting Asia and Europe.", history.getId());

        assertNotNull(created.getId());
        assertEquals("The Silk Road", created.getTitle());
        assertEquals(history.getId(), created.getCategory().getId());
        assertNotNull(created.getCreated());
        assertEquals(before + 1, articleService.findAll().size());
    }

    @Test
    void emptyOrToShortInputIsRejected() {
        assertThrows(InvalidInputException.class,
                () -> articleService.create("   ", "A long enough body for the article.", history.getId()));
        assertThrows(InvalidInputException.class,
                () -> articleService.create("Title", "too short", history.getId()));
        assertThrows(InvalidInputException.class,
                () -> articleService.create("Title", "A long enough body for the article.", null));
    }

    @Test
    void updateChangesTheFieldsAndDeleteRemovesTheArticle() throws Exception {
        Article created = articleService.create("Old title",
                "This is the old article text and it is long enough.", history.getId());

        articleService.update(created.getId(), "New title",
                "This is the new article text and it is long enough.", history.getId());
        Article updated = articleService.findById(created.getId());
        assertEquals("New title", updated.getTitle());
        assertTrue(updated.getBody().startsWith("This is the new"));

        articleService.delete(created.getId());
        assertTrue(articleRepository.findById(created.getId()).isEmpty());
    }

    @Test
    void findByIdThrowsForAnUnknownId() {
        assertThrows(com.mpoly.wiki.exception.ResourceNotFoundException.class,
                () -> articleService.findById(9999L));
    }

    @Test
    void articlesAreFilteredByCategory() {
        List<Article> historyArticles = articleService.findByCategory(history.getId());

        assertFalse(historyArticles.isEmpty());
        for (Article article : historyArticles) {
            assertEquals(history.getId(), article.getCategory().getId());
        }
    }

    @Test
    void previewIsCutToAboutOneHundredAndFortyCharacters() {
        String body = "word ".repeat(80).trim();
        Article article = new Article(1L, "Preview test", body, null, history);

        String preview = article.getPreview();
        assertTrue(preview.length() <= Article.PREVIEW_LENGTH + 3);
        assertTrue(preview.endsWith("..."));
    }

    @Test
    void recentArticlesAreNewestFirstAndLimited() {
        List<Article> recent = articleService.findRecent(3);

        assertEquals(3, recent.size());
        for (int i = 1; i < recent.size(); i++) {
            assertFalse(recent.get(i).getCreated().isAfter(recent.get(i - 1).getCreated()));
        }
    }
}
