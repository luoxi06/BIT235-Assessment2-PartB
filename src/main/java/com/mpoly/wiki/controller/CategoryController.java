// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.controller;

import com.mpoly.wiki.model.Category;
import com.mpoly.wiki.service.ArticleService;
import com.mpoly.wiki.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Public category pages: the list of categories and the articles inside one
 * category. The category name on an article page links here.
 */
@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final ArticleService articleService;

    public CategoryController(CategoryService categoryService, ArticleService articleService) {
        this.categoryService = categoryService;
        this.articleService = articleService;
    }

    /**
     * All categories with the number of articles each one holds.
     */
    @GetMapping
    public String list(Model model) {
        List<Category> categories = categoryService.findAll();
        Map<Long, Long> counts = new HashMap<>();
        for (Category category : categories) {
            counts.put(category.getId(), articleService.countByCategory(category.getId()));
        }
        model.addAttribute("categories", categories);
        model.addAttribute("counts", counts);
        return "categories";
    }

    /**
     * A single category: its description and the articles that belong to it.
     */
    @GetMapping("/{id}")
    public String view(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.findById(id);
        model.addAttribute("category", category);
        model.addAttribute("articles", articleService.findByCategory(id));
        return "category";
    }
}
