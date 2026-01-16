package com.example.personal_blog.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.personal_blog.dto.ArticleDTO;

/**
 * Service for reading and writing article content to markdown files
 */
@Service
public class ArticleFileStorageService {

    @Value("${articles.storage.path:articles}")
    private String articlesDirectory;

    private static final Pattern FRONT_MATTER_PATTERN = Pattern.compile(
        "^---\\s*\\n(.*?)\\n---\\s*\\n(.*)$",
        Pattern.DOTALL
    );

    /**
     * Generates a file path for an article
     */
    public String generateFilePath(int articleId) {
        return articlesDirectory + "/" + articleId + ".md";
    }

    /**
     * Writes article content to a markdown file
     */
    public void writeArticleToFile(ArticleDTO article) throws IOException {
        // Ensure the articles directory exists
        Path dirPath = Paths.get(articlesDirectory);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }

        // Build markdown content with front matter
        StringBuilder content = new StringBuilder();
        content.append("---\n");
        content.append("title: ").append(article.getTitle()).append("\n");
        content.append("author: ").append(article.getAuthor()).append("\n");
        content.append("category: ").append(article.getCategory()).append("\n");
        content.append("publishedDate: ").append(article.getPublishedDate()).append("\n");
        content.append("---\n\n");
        content.append(article.getContent());

        // Write to file
        Path filePath = Paths.get(article.getFilePath());
        Files.writeString(filePath, content.toString());
    }

    /**
     * Reads article content from a markdown file
     */
    public ArticleDTO readArticleFromFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            throw new IOException("Article file not found: " + filePath);
        }

        String fileContent = Files.readString(path);

        // Parse front matter and content
        Matcher matcher = FRONT_MATTER_PATTERN.matcher(fileContent);

        if (!matcher.matches()) {
            throw new IOException("Invalid markdown format: missing front matter");
        }

        String frontMatter = matcher.group(1);
        String content = matcher.group(2).trim();

        // Parse front matter fields
        ArticleDTO article = new ArticleDTO();
        article.setFilePath(filePath);
        article.setContent(content);

        String[] lines = frontMatter.split("\n");
        for (String line : lines) {
            String[] parts = line.split(":", 2);
            if (parts.length == 2) {
                String key = parts[0].trim();
                String value = parts[1].trim();

                switch (key) {
                    case "title":
                        article.setTitle(value);
                        break;
                    case "author":
                        article.setAuthor(value);
                        break;
                    case "category":
                        article.setCategory(value);
                        break;
                    case "publishedDate":
                        article.setPublishedDate(LocalDate.parse(value, DateTimeFormatter.ISO_LOCAL_DATE));
                        break;
                }
            }
        }

        return article;
    }

    /**
     * Deletes an article file
     */
    public void deleteArticleFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        if (Files.exists(path)) {
            Files.delete(path);
        }
    }
}
