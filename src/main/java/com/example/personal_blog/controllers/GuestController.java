package com.example.personal_blog.controllers;


import com.example.personal_blog.dto.ArticleDTO;
import com.example.personal_blog.services.ArticleManagementService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.IOException;
import java.util.List;

/**
 * GuestController handles all public-facing pages
 * These pages can be accessed by anyone without authentication
 */
@Controller  // Tells Spring this is a controller that returns views (HTML pages)
public class GuestController {

    // Inject the ArticleManagementService to access business logic and data
    // This is dependency injection - Spring automatically provides the service
    private final ArticleManagementService articleManagementService;

    // Constructor injection (recommended way)
    // Spring will automatically inject ArticleManagementService when creating this controller
    public GuestController(ArticleManagementService articleManagementService) {
        this.articleManagementService = articleManagementService;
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
        try {
            // Step 1: Get all articles from the database and files (sorted by date, newest first)
            List<ArticleDTO> articles = articleManagementService.findAllByOrderByPublishedDateDesc();

            System.out.println("DEBUG: Loaded " + articles.size() + " articles");
            for (ArticleDTO article : articles) {
                System.out.println("  - Article: " + article.getTitle() + " (ID: " + article.getId() + ", FilePath: " + article.getFilePath() + ")");
            }

            // Step 2: Add the articles to the model with the name "articles"
            // The Thymeleaf template will access this using ${articles}
            model.addAttribute("articles", articles);
        } catch (IOException e) {
            System.err.println("ERROR loading articles: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("errorMessage", "Error loading articles: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("UNEXPECTED ERROR: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("errorMessage", "Unexpected error: " + e.getMessage());
        }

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

        try {
            // Step 1: Get the specific article from database and file
            ArticleDTO article = articleManagementService.findById(id);

            // Step 3: Add article to model
            model.addAttribute("article", article);

            // Step 4: Return view name
            // Spring looks for templates/article.html
            return "article";
        } catch (IOException e) {
            model.addAttribute("errorMessage", "Error loading article: " + e.getMessage());
            return "error/404";  // You would create templates/error/404.html
        } catch (RuntimeException e) {
            // Article not found
            return "error/404";
        }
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