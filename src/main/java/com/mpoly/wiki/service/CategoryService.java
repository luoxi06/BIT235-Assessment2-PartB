// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.service;

import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.exception.ResourceNotFoundException;
import com.mpoly.wiki.model.Category;

import java.util.List;

/**
 * Business rules for categories.
 */
public interface CategoryService {

    List<Category> findAll();

    Category findById(Long id) throws ResourceNotFoundException;

    Category create(String name, String description) throws InvalidInputException;

    long count();
}
