package com.example.personal_blog.controllers;

import com.example.personal_blog.entities.article;
import com.example.personal_blog.services.articleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * AdminController handles all admin operations
 * These pages require authentication (will be configured in Security)
 */
@Controller  // Marks this as a controller
@RequestMapping("/admin")  // All URLs in this controller start with /admin
public class AdminController {

    // Inject the ArticleService
    private final articleService articleService;

    // Constructor injection
    public AdminController(articleService articleService) {
        this.articleService = articleService;
    }

    /**
     * ADMIN DASHBOARD - Shows list of articles with edit/delete options
     * URL: http://localhost:8080/admin
     * 
     * This is similar to the home page but will have action buttons
     */
    @GetMapping  // Since class has @RequestMapping("/admin"), this handles GET /admin
    public String showDashboard(Model model) {
        // Get all articles
        List<article> articles = articleService.
        
        // Add to model
        model.addAttribute("articles", articles);
        
        // Return dashboard view
        // Spring looks for templates/admin/dashboard.html
        return "admin/dashboard";
    }

    /**
     * SHOW NEW ARTICLE FORM - Display empty form to create new article
     * URL: http://localhost:8080/admin/article/new
     */
    @GetMapping("/article/new")
    public String showNewArticleForm(Model model) {
        // Create a new empty Article object
        // This is important for form binding in Thymeleaf
        article article = new article();
        
        // Add to model with name "article"
        // The form will bind to this object using th:object="${article}"
        model.addAttribute("article", article);
        
        // Return the form view
        // We'll use the same form for both create and edit
        return "admin/article-form";
    }

    /**
     * CREATE NEW ARTICLE - Process form submission to create article
     * URL: http://localhost:8080/admin/article (POST request)
     *
     * @param article - Spring automatically binds form data to this object
     * @param redirectAttributes - to pass success message after redirect
     */
    @PostMapping("/article")  // Same path as the form action, but POST method
    public String createArticle(@ModelAttribute article article,
                                RedirectAttributes redirectAttributes) {
        // @ModelAttribute tells Spring to bind form fields to the Article object
        // Form field names must match Article field names
        
        // Save the article to database
        articleService.saveArticle(article);
        
        // Add a success message to show on the dashboard
        // This message will survive the redirect
        redirectAttributes.addFlashAttribute("successMessage",
                                            "Article created successfully!");
        
        // Redirect to dashboard after successful creation
        // Using "redirect:" prevents duplicate submission if user refreshes
        return "redirect:/admin";
    }

    /**
     * SHOW EDIT ARTICLE FORM - Display form pre-filled with existing article
     * URL: http://localhost:8080/admin/article/edit/5 (where 5 is article ID)
     */
    @GetMapping("/article/edit/{id}")
    public String showEditArticleForm(@PathVariable int id, Model model) {
        // Get the existing article from database
        article article = articleService.findById(id);
        
        // Check if article exists
        if (article == null) {
            // Could redirect to dashboard with error message
            return "redirect:/admin";
        }
        
        // Add article to model
        // The form will be pre-filled with this article's data
        model.addAttribute("article", article);
        
        // Use the same form template as "new article"
        // The form will detect if article has an ID (edit mode) or not (create mode)
        return "admin/article-form";
    }

    /**
     * UPDATE EXISTING ARTICLE - Process form submission to update article
     * URL: http://localhost:8080/admin/article/5 (where 5 is article ID)
     */
    @PostMapping("/article/{id}")
    public String updateArticle(@PathVariable Long id,
                            @ModelAttribute article article,
                            RedirectAttributes redirectAttributes) {
        // The article object from the form might not have the ID set
        // So we explicitly set it from the path variable
        article.setId(id);
        
        // Update the article in database
        articleService.update(article);
        
        // Add success message
        redirectAttributes.addFlashAttribute("successMessage",
                                            "Article updated successfully!");
        
        // Redirect to dashboard
        return "redirect:/admin";
    }

    /**
     * DELETE ARTICLE - Remove article from database
     * URL: http://localhost:8080/admin/article/delete/5
     * 
     * Note: In real applications, you might use @DeleteMapping with JavaScript
     * For simplicity, we're using GET which works with simple HTML links
     */
    @GetMapping("/article/delete/{id}")
    public String deleteArticle(@PathVariable int id,
            RedirectAttributes redirectAttributes) {
        // Delete the article
        articleService.delete(id);
        
        // Add success message
        redirectAttributes.addFlashAttribute("successMessage",
                                            "Article deleted successfully!");
        
        // Redirect to dashboard
        return "redirect:/admin";
    }

    /**
     * ALTERNATIVE DELETE using POST (more RESTful)
     * Uncomment this and comment the GET version above if you want to use POST
     * You'll need to use a form in your template instead of a simple link
     */
    // @PostMapping("/article/delete/{id}")
    // public String deleteArticlePost(@PathVariable Long id,
    //                                 RedirectAttributes redirectAttributes) {
    //     articleService.deleteArticle(id);
    //     redirectAttributes.addFlashAttribute("successMessage",
    //                                         "Article deleted successfully!");
    //     return "redirect:/admin";
    // }
}