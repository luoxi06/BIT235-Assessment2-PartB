// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.service.impl;

import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.model.Category;
import com.mpoly.wiki.repository.InMemoryCategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for the category rules.
 */
class CategoryServiceImplTest {

    private InMemoryCategoryRepository repository;
    private CategoryServiceImpl categoryService;

    @BeforeEach
    void setUp() {
        repository = new InMemoryCategoryRepository();
        categoryService = new CategoryServiceImpl(repository);
    }

    @Test
    void aValidCategoryIsCreated() throws InvalidInputException {
        Category created = categoryService.create("Science", "Science articles");

        assertNotNull(created.getId());
        assertEquals("Science", created.getName());
        assertEquals("Science articles", created.getDescription());
        assertEquals(4, categoryService.findAll().size());
    }

    @Test
    void blankOrDuplicateNamesAreRejected() {
        assertThrows(InvalidInputException.class, () -> categoryService.create("   ", ""));
        assertThrows(InvalidInputException.class, () -> categoryService.create("History", "again"));
        assertThrows(InvalidInputException.class,
                () -> categoryService.create("A very long category name that is clearly over forty characters",
                        ""));
    }

    @Test
    void anUnknownIdGivesANotFoundError() {
        assertThrows(com.mpoly.wiki.exception.ResourceNotFoundException.class,
                () -> categoryService.findById(12345L));
    }

    @Test
    void theThreeStarterCategoriesExist() {
        assertTrue(repository.findByName("History").isPresent());
        assertTrue(repository.findByName("Biology").isPresent());
        assertTrue(repository.findByName("Computing").isPresent());
    }
}
