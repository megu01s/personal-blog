# Personal Blog - Spring Boot Application

A minimalist personal blog application built with Spring Boot, featuring file-based article storage using Markdown files.
If you have any suggestion feel free to let me know!

*I didn't know how to save the article that was edited on the web front on every relaunch. So I took a smart sync mechanism approach to trick the PersonalBlogApplication.java with a logic.
The fix reconnects orphaned markdown files to the database by creating database records for them on startup, but only when the database is empty. Once articles exist in the database, new articles work normally because they create both the database record AND the file at the same time.

** I'm a bit of a hardware nerd, so the articles on this project comes from various web sources that illustrate the actual state of gaming hardware in 2026. These are examples for my project and have no meaning or rights

**Project Reference:** https://roadmap.sh/projects/personal-blog

## Features

- 📝 Create, read, update, and delete blog articles
- 📄 Articles stored as Markdown files with front matter
- 🎨 Minimalist beige and black design
- 🔐 Admin authentication with Spring Security
- 💾 MySQL database for metadata
- 🎯 File-based content storage

## Technologies Used

- **Backend:** Spring Boot 3.5.9, Java 21
- **Database:** MySQL
- **ORM:** Spring Data JPA / Hibernate
- **Security:** Spring Security
- **Template Engine:** Thymeleaf
- **Frontend:** Bootstrap 5.3.0, Custom CSS
- **Storage:** File-based Markdown storage

## Prerequisites

Before running this project, ensure you have:

- **Java 21** or higher installed
- **Maven** installed
- **MySQL** server running
- **Git** (optional, for cloning)

## Database Setup

1. **Start MySQL server** on your machine

2. **Update database credentials** in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/personal-blog?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=
spring.datasource.username=root
spring.datasource.password=YourPassword
```

3. The database will be created automatically on first run (thanks to `createDatabaseIfNotExist=true`)

## How to Launch the Project

### Option 1: Using Maven (Command Line)

1. **Clone or navigate to the project directory:**

```bash
cd "c:\Users\lhuihong\Documents\Spring Framework\Spring MVC Projects\personal-blog"
```

2. **Build the project:**

```bash
mvn clean install
```

3. **Run the application:**

```bash
mvn spring-boot:run
```

4. **Access the application:**
   - Home page: http://localhost:8080/
   - Admin dashboard: http://localhost:8080/admin
   - Login page: http://localhost:8080/login

### Option 2: Using IDE (Eclipse/IntelliJ/VS Code)

1. **Import the project** as a Maven project
2. **Wait for dependencies** to download
3. **Run the main class:**
   - Navigate to `src/main/java/com/example/personal_blog/PersonalBlogApplication.java`
   - Right-click and select "Run As > Java Application" (Eclipse) or "Run" (IntelliJ)
4. **Access the application** at http://localhost:8080/

### Option 3: Using JAR file

1. **Build the JAR:**

```bash
mvn clean package
```

2. **Run the JAR:**

```bash
java -jar target/personal-blog-lisa-0.0.1-SNAPSHOT.jar
```

## Default Login Credentials

The application uses Spring Security with in-memory authentication:

- **Username:** `admin`
- **Password:** `admin123`

> **Note:** These credentials are configured in `SecurityConfig.java`

## Project Structure

```
personal-blog/
├── src/
│   ├── main/
│   │   ├── java/com/example/personal_blog/
│   │   │   ├── config/           # Security configuration
│   │   │   ├── controllers/      # MVC Controllers
│   │   │   ├── dao/              # Data Access Objects (Repositories)
│   │   │   ├── dto/              # Data Transfer Objects
│   │   │   ├── entities/         # JPA Entities
│   │   │   └── services/         # Business Logic Services
│   │   └── resources/
│   │       ├── templates/        # Thymeleaf HTML templates
│   │       └── application.properties
│   └── test/                     # Test files
├── articles/                     # Markdown files storage (created at runtime)
├── pom.xml                       # Maven dependencies
└── README.md
```

## How Article Storage Works

### Markdown File Format

Each article is stored as a separate `.md` file in the `articles/` directory:

```markdown
---
title: My First Article
author: John Doe
category: Technology
publishedDate: 2026-01-16
---

# My First Article

This is the content of the article. It supports **markdown** formatting.

## Subheading

More content here...
```

### Storage Flow

1. **Create Article:**
   - Metadata saved to MySQL database (id, filePath, image, dates)
   - Content written to `articles/{id}.md` file

2. **Read Article:**
   - Metadata retrieved from database
   - Content read from markdown file
   - Combined into ArticleDTO object

3. **Update Article:**
   - Database record updated
   - Markdown file overwritten with new content

4. **Delete Article:**
   - Markdown file deleted
   - Database record removed

## Usage Guide

### Creating a New Article

1. Login at http://localhost:8080/login
2. Navigate to Admin Dashboard
3. Click "New Article"
4. Fill in the form:
   - Title
   - Author
   - Category
   - Content (supports Markdown)
   - Published Date
5. Click "Save"
6. Check the `articles/` directory for the new `.md` file

### Viewing Articles

- **Public:** Visit http://localhost:8080/ to see all articles
- **Detail:** Click on any article to view full content
- **Admin:** Login to manage articles

### Editing/Deleting Articles

1. Login to admin dashboard
2. Click "Edit" or "Delete" next to any article
3. Make changes and save

## Configuration

### Article Storage Path

To change where articles are stored, edit `application.properties`:

```properties
articles.storage.path=articles
```

You can use an absolute path:

```properties
articles.storage.path=C:/blog-articles
```

### Database Configuration

The application uses `create-drop` mode for development:

```properties
spring.jpa.hibernate.ddl-auto=create-drop
```

For production, change to:

```properties
spring.jpa.hibernate.ddl-auto=update
```

## Troubleshooting

### Issue: Application won't start

**Solution:** Check if MySQL is running and credentials are correct

### Issue: Articles directory not created

**Solution:** Ensure the application has write permissions in the project directory

### Issue: Can't login

**Solution:** Verify you're using the correct credentials (admin/admin123)

### Issue: Articles not appearing

**Solution:** Check the `articles/` directory exists and contains `.md` files with proper format

## Development Notes

- **Database schema** is recreated on each restart (dev mode)
- **Existing articles** will be lost when restarting in `create-drop` mode
- **Article files** persist in the `articles/` directory even after restart
- Remember to **change security settings** for production deployment

## Contributing

This is a learning project. Feel free to fork and experiment!

## License

This project is created for educational purposes.

## Author

Lisa - Spring Framework Learning Project
