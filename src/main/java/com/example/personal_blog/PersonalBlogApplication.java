package com.example.personal_blog;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.personal_blog.entities.article;
import com.example.personal_blog.services.articleService;

import lombok.RequiredArgsConstructor;

@SpringBootApplication
@RequiredArgsConstructor
public class PersonalBlogApplication implements CommandLineRunner {

	private final articleService articleService;

	public static void main(String[] args) {
		SpringApplication.run(PersonalBlogApplication.class, args);
	}
    @Override
    public void run(String... args) throws Exception {
     

    }


}
