package com.example.personal_blog;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.example.personal_blog.dto.ArticleDTO;
import com.example.personal_blog.services.ArticleManagementService;

import lombok.RequiredArgsConstructor;

@SpringBootApplication
@RequiredArgsConstructor
@EnableJpaAuditing
public class PersonalBlogApplication implements CommandLineRunner {

	private final ArticleManagementService articleManagementService;

	public static void main(String[] args) {
		SpringApplication.run(PersonalBlogApplication.class, args);
	}
    @Override
    public void run(String... args) throws Exception {
        // Application started successfully
        // No sample data - create articles through the admin interface at http://localhost:8080/admin
        System.out.println("✓ Personal Blog application started successfully!");
        System.out.println("✓ Visit http://localhost:8080/ to view your blog");
        System.out.println("✓ Login at http://localhost:8080/login (admin/admin123) to create articles");
    }


}
