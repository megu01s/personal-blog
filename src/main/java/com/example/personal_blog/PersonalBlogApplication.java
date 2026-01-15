package com.example.personal_blog;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.example.personal_blog.entities.article;
import com.example.personal_blog.services.articleService;

import lombok.RequiredArgsConstructor;

@SpringBootApplication
@RequiredArgsConstructor
@EnableJpaAuditing
public class PersonalBlogApplication implements CommandLineRunner {

	private final articleService articleService;

	public static void main(String[] args) {
		SpringApplication.run(PersonalBlogApplication.class, args);
	}
    @Override
    public void run(String... args) throws Exception {
        article art1 = article.builder()
		.title("Art1")
		.content("Content1")
		.author("Author1")
		.category("Category1")
		.publishedDate(LocalDate.of(2023, 5, 1))
		.build();
		article art2 = article.builder()
		.title("Art2")
		.content("Content2")
		.author("Author2")
		.category("Category2")
		.publishedDate(LocalDate.of(2023, 5, 2))
		.build();
		article art3 = article.builder()
		.title("Art3")
		.content("Content3")
		.author("Author3")
		.category("Category3")
		.publishedDate(LocalDate.of(2023, 5, 3))
		.build();
		articleService.save(art1);
		articleService.save(art2);
		articleService.save(art3);

    }


}
