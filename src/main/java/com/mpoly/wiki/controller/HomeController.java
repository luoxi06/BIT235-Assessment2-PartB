// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.controller;

import com.mpoly.wiki.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Home page: a preview of the most recent articles with a "Read more" link.
 */
@Controller
public class HomeController {

    // How many recent articles the home page shows.
    private static final int RECENT_LIMIT = 5;

    private final ArticleService articleService;

    public HomeController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("articles", articleService.findRecent(RECENT_LIMIT));
        return "home";
    }
}
