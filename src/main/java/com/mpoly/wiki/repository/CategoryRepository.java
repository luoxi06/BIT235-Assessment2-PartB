// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Category;

import java.util.List;
import java.util.Optional;

/**
 * Data access for categories.
 */
public interface CategoryRepository {

    List<Category> findAll();

    Optional<Category> findById(Long id);

    Optional<Category> findByName(String name);

    Category save(Category category);
}
