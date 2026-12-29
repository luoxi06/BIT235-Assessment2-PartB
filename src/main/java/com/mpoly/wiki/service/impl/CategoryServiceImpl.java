// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.service.impl;

import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.exception.ResourceNotFoundException;
import com.mpoly.wiki.model.Category;
import com.mpoly.wiki.repository.CategoryRepository;
import com.mpoly.wiki.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Category rules: a category needs a name, the name has to be unique and it
 * must not be longer than 40 characters.
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    private static final int NAME_MAX = 40;
    private static final int DESCRIPTION_MAX = 200;

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category findById(Long id) throws ResourceNotFoundException {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category " + id + " was not found."));
    }

    @Override
    public Category create(String name, String description) throws InvalidInputException {
        String cleanName = (name == null) ? "" : name.trim();
        String cleanDescription = (description == null) ? "" : description.trim();

        if (cleanName.isEmpty()) {
            throw new InvalidInputException("Please enter a category name.");
        }
        if (cleanName.length() < 2) {
            throw new InvalidInputException("The category name must be at least 2 characters long.");
        }
        if (cleanName.length() > NAME_MAX) {
            throw new InvalidInputException("The category name must be " + NAME_MAX + " characters or fewer.");
        }
        if (cleanDescription.length() > DESCRIPTION_MAX) {
            throw new InvalidInputException(
                    "The description must be " + DESCRIPTION_MAX + " characters or fewer.");
        }
        if (categoryRepository.findByName(cleanName).isPresent()) {
            throw new InvalidInputException("A category called \"" + cleanName + "\" already exists.");
        }

        return categoryRepository.save(new Category(null, cleanName, cleanDescription));
    }

    @Override
    public long count() {
        return categoryRepository.findAll().size();
    }
}
