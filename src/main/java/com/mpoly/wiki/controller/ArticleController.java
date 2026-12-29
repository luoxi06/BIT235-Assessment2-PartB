// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.controller;

import com.mpoly.wiki.exception.ResourceNotFoundException;
import com.mpoly.wiki.model.Article;
import com.mpoly.wiki.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Public article pages: the list of all articles and one article on its own.
 * Both pages can be read by guests; links to the admin area are guarded by
 * the LoginInterceptor.
 */
@Controller
@RequestMapping("/articles")
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    /**
     * All articles, newest first.
     */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("articles", articleService.findAll());
        return "articles";
    }

    /**
     * One article: title, created date, category link and the text.
     */
    @GetMapping("/{id}")
    public String view(@PathVariable("id") Long id, Model model) {
        Article article = articleService.findById(id);
        model.addAttribute("article", article);
        return "article";
    }
}
