package com.example.personal_blog;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.example.personal_blog.dao.articleDao;
import com.example.personal_blog.entities.article;
import com.example.personal_blog.services.ArticleFileStorageService;
import com.example.personal_blog.services.ArticleManagementService;

import lombok.RequiredArgsConstructor;

@SpringBootApplication
@RequiredArgsConstructor
@EnableJpaAuditing
public class PersonalBlogApplication implements CommandLineRunner {

	private final ArticleManagementService articleManagementService;
	private final articleDao articleDao;
	private final ArticleFileStorageService fileStorageService;

	public static void main(String[] args) {
		SpringApplication.run(PersonalBlogApplication.class, args);
	}
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Personal Blog application started successfully!");

        // Check if database is empty and markdown files exist
        long articleCount = articleDao.count();
        Path articlesDir = Paths.get("articles");

        if (articleCount == 0 && Files.exists(articlesDir)) {
            System.out.println("Database is empty but markdown files found. Creating database records...");

            // Check for existing markdown files and create database records
            for (int i = 1; i <= 10; i++) {
                Path filePath = Paths.get("articles/" + i + ".md");
                if (Files.exists(filePath)) {
                    try {
                        // Create database record pointing to the existing file
                        article entity = new article();
                        entity.setFilePath("articles/" + i + ".md");
                        articleDao.save(entity);

                        System.out.println("Created database record for " + filePath);
                    } catch (Exception e) {
                        System.err.println("Error creating record for " + filePath + ": " + e.getMessage());
                    }
                }
            }
            System.out.println("Database records created for existing markdown files!");
        }

        System.out.println("Visit http://localhost:8080/ to view your blog");
        System.out.println("Login at http://localhost:8080/login (admin/admin123) to create articles");
    }


}
