// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.controller;

import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.exception.ResourceNotFoundException;
import com.mpoly.wiki.form.ArticleForm;
import com.mpoly.wiki.form.CategoryForm;
import com.mpoly.wiki.model.Article;
import com.mpoly.wiki.model.Category;
import com.mpoly.wiki.service.ArticleService;
import com.mpoly.wiki.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The admin console. Everything in this controller sits under /admin, and the
 * LoginInterceptor only lets a logged in admin through.
 *
 * Article CRUD: list (all), create, edit (update), delete with a confirmation
 * page. Categories can be listed and created.
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public AdminController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    /**
     * Admin console home: all articles with Edit and Delete links.
     */
    @GetMapping({"", "/"})
    public String console(Model model) {
        model.addAttribute("articles", articleService.findAll());
        return "admin/articles";
    }

    // ------------------------------------------------------------------ create

    @GetMapping("/articles/new")
    public String newArticleForm(Model model) {
        model.addAttribute("articleForm", new ArticleForm());
        prepareArticleForm(model, false, null);
        return "admin/article-form";
    }

    @PostMapping("/articles")
    public String createArticle(@ModelAttribute("articleForm") ArticleForm form, Model model) {
        try {
            Article created = articleService.create(form.getTitle(), form.getBody(), form.getCategoryId());
            return "redirect:/admin?created=" + created.getTitle().replace(" ", "%20");
        } catch (InvalidInputException e) {
            // Show the form again with the message; what was typed is kept.
            model.addAttribute("errorMessage", e.getMessage());
            prepareArticleForm(model, false, null);
            return "admin/article-form";
        }
    }

    // ------------------------------------------------------------------ update

    @GetMapping("/articles/{id}/edit")
    public String editArticleForm(@PathVariable("id") Long id, Model model) {
        Article article = articleService.findById(id);

        ArticleForm form = new ArticleForm();
        form.setTitle(article.getTitle());
        form.setBody(article.getBody());
        form.setCategoryId(article.getCategory().getId());

        model.addAttribute("article", article);
        model.addAttribute("articleForm", form);
        prepareArticleForm(model, true, id);
        return "admin/article-form";
    }

    @PostMapping("/articles/{id}")
    public String updateArticle(@PathVariable("id") Long id,
                                @ModelAttribute("articleForm") ArticleForm form,
                                Model model) {
        try {
            articleService.update(id, form.getTitle(), form.getBody(), form.getCategoryId());
            return "redirect:/admin?updated";
        } catch (InvalidInputException e) {
            model.addAttribute("errorMessage", e.getMessage());
            prepareArticleForm(model, true, id);
            return "admin/article-form";
        }
    }

    // ------------------------------------------------------------------ delete

    /**
     * A page with a Delete button next to every article.
     */
    @GetMapping("/articles/delete")
    public String deleteList(Model model) {
        model.addAttribute("articles", articleService.findAll());
        return "admin/article-delete-list";
    }

    /**
     * Confirmation page: "Are you sure you want to delete this article?"
     */
    @GetMapping("/articles/{id}/delete")
    public String confirmDelete(@PathVariable("id") Long id, Model model) {
        Article article = articleService.findById(id);
        model.addAttribute("article", article);
        return "admin/article-delete-confirm";
    }

    /**
     * Performs the delete when the admin presses Delete on the confirmation page.
     */
    @PostMapping("/articles/{id}/delete")
    public String deleteArticle(@PathVariable("id") Long id) {
        articleService.delete(id);
        return "redirect:/admin?deleted";
    }

    // ------------------------------------------------------------------ categories

    @GetMapping("/categories")
    public String categories(Model model) {
        List<Category> categories = categoryService.findAll();
        Map<Long, Long> counts = new HashMap<>();
        for (Category category : categories) {
            counts.put(category.getId(), articleService.countByCategory(category.getId()));
        }
        model.addAttribute("categories", categories);
        model.addAttribute("counts", counts);
        return "admin/categories";
    }

    @GetMapping("/categories/new")
    public String newCategoryForm(Model model) {
        model.addAttribute("categoryForm", new CategoryForm());
        return "admin/category-form";
    }

    @PostMapping("/categories")
    public String createCategory(@ModelAttribute("categoryForm") CategoryForm form, Model model) {
        try {
            Category created = categoryService.create(form.getName(), form.getDescription());
            return "redirect:/admin/categories?created=" + created.getName().replace(" ", "%20");
        } catch (InvalidInputException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "admin/category-form";
        }
    }

    /**
     * Values the article form template needs in both the create and edit case.
     */
    private void prepareArticleForm(Model model, boolean editing, Long articleId) {
        model.addAttribute("editing", editing);
        model.addAttribute("articleId", articleId);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("formAction", editing ? "/admin/articles/" + articleId : "/admin/articles");
    }
}
