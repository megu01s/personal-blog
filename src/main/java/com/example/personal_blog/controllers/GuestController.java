package com.example.personal_blog.controllers;


import com.example.personal_blog.entities.article;
import com.example.personal_blog.services.articleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * GuestController handles all public-facing pages
 * These pages can be accessed by anyone without authentication
 */
@Controller  // Tells Spring this is a controller that returns views (HTML pages)
public class GuestController {

    // Inject the ArticleService to access business logic and data
    // This is dependency injection - Spring automatically provides the service
    private final articleService articleService;

    // Constructor injection (recommended way)
    // Spring will automatically inject ArticleService when creating this controller
    public GuestController(articleService articleService) {
        this.articleService = articleService;
    }

    /**
     * HOME PAGE - Shows list of all articles
     * URL: http://localhost:8080/
     *
     * @param model - Spring's Model object to pass data to the view
     * @return - name of the template to render (home.html)
     */
    @GetMapping("/")  // This method handles GET requests to the root URL "/"
    public String showHomePage(Model model) {
        // Step 1: Get all articles from the database (sorted by date, newest first)
        List<article> articles = articleService.findAllByOrderByPublishedDateDesc();
        
        // Step 2: Add the articles to the model with the name "articles"
        // The Thymeleaf template will access this using ${articles}
        model.addAttribute("articles", articles);
        
        // Step 3: Return the view name
        // Spring looks for templates/home.html
        return "home";
    }

    /**
     * ARTICLE DETAIL PAGE - Shows a single article
     * URL: http://localhost:8080/article/5 (where 5 is the article ID)
     *
     * @param id - extracted from the URL path (the {id} part)
     * @param model - to pass data to the view
     * @return - name of the template to render (article.html)
     */
    @GetMapping("/article/{id}")  // {id} is a path variable that captures the article ID from URL
    public String showArticle(@PathVariable int id, Model model) {
        // @PathVariable tells Spring to extract the {id} from the URL and put it in the 'id' parameter
        // Example: /article/5 → id = 5
        
        // Step 1: Get the specific article from database
        article article = articleService.findById(id);
        
        // Step 2: Check if article exists
        // If article doesn't exist, getArticleById might return null or throw exception
        // depending on how you implemented your service
        if (article == null) {
            // Option 1: Return an error page
            return "error/404";  // You would create templates/error/404.html
            
            // Option 2: Throw exception (uncomment below and comment above)
            // throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Article not found");
        }
        
        // Step 3: Add article to model
        model.addAttribute("article", article);
        
        // Step 4: Return view name
        // Spring looks for templates/article.html
        return "article";
    }

    /**
     * ALTERNATIVE: If you want a separate "about" page or other public pages
     * You can add more methods here following the same pattern
     */
    // @GetMapping("/about")
    // public String showAboutPage() {
    //     return "about";  // renders templates/about.html
    // }


    /**
 * LOGIN PAGE - Show the login form
 * URL: http://localhost:8080/login
 */
@GetMapping("/login")
public String showLoginPage() {
    // Simply return the login view name
    // Spring Security will handle the actual authentication
    return "login";
}
}