package com.example.personal_blog.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SecurityConfig - Configures Spring Security for the blog application
 *
 * This class defines:
 * 1. Which URLs are public (guest section)
 * 2. Which URLs require authentication (admin section)
 * 3. How users log in
 * 4. Admin user credentials (in-memory for simplicity)
 */
@Configuration  // Tells Spring this is a configuration class
@EnableWebSecurity  // Enables Spring Security for the application
public class SecurityConfig {

    /**
     * STEP 1: Configure Security Rules (Authorization)
     *
     * This bean defines which URLs are accessible to whom
     * This is the main security configuration method
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Configure URL authorization rules
            .authorizeHttpRequests(authorize -> authorize
                // PUBLIC URLS - Anyone can access these without logging in
                .requestMatchers("/", "/login/**", "/article/**", "/css/**", "/js/**", "/images/**").permitAll()
                // Explanation:
                // "/" - home page
                // "/article/**" - all article detail pages (** means any path after /article/)
                // "/css/**", "/js/**", "/images/**" - static resources (CSS, JavaScript, images)
                
                // ADMIN URLS - Require authentication
                .requestMatchers("/admin/**").authenticated()
                // Explanation:
                // "/admin/**" - all URLs starting with /admin require login
                // .authenticated() means user must be logged in
                
                // ANY OTHER REQUEST - Require authentication (default secure)
                .anyRequest().authenticated()
                // This is a catch-all rule for any URL not matched above
            )
            
            // Configure Login Form
            .formLogin(form -> form
                .loginPage("/login")  // URL for custom login page (you'll create this template)
                .permitAll()  // Everyone can access the login page
                .defaultSuccessUrl("/admin", true)  // After successful login, redirect to admin dashboard
                // true = always redirect to /admin even if user tried to access different page
            )
            
            // Configure Logout
            .logout(logout -> logout
                .logoutUrl("/logout")  // URL to trigger logout
                .logoutSuccessUrl("/")  // After logout, redirect to home page
                .permitAll()  // Everyone can access logout
            );
        
        // Return the configured HttpSecurity as a SecurityFilterChain
        return http.build();
    }

    /**
     * STEP 2: Define Admin User (Authentication)
     * 
     * This bean creates an in-memory user (hardcoded credentials)
     * For learning purposes only - in production, use database authentication
     */
    @Bean
    public UserDetailsService userDetailsService() {
        // Create a user with username, password, and role
        UserDetails admin = User.builder()
            .username("admin")  // Username to log in
            .password(passwordEncoder().encode("admin123"))  // Password (encoded with BCrypt)
            // IMPORTANT: Change "admin123" to your desired password
            // The password is encrypted using passwordEncoder() before storing
            .roles("ADMIN")  // User role - you can use this for role-based access later
            .build();
        
        // Return an InMemoryUserDetailsManager containing our admin user
        // This stores the user in memory (not in database)
        return new InMemoryUserDetailsManager(admin);
    }

    /**
     * STEP 3: Password Encoder Bean
     *
     * BCrypt is a secure password hashing algorithm
     * Never store passwords in plain text!
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCryptPasswordEncoder uses BCrypt hashing algorithm
        // It automatically adds salt and is resistant to brute-force attacks
        return new BCryptPasswordEncoder();
    }

    /*
     * ============================================================================
     * EXPLANATION OF KEY CONCEPTS:
     * ============================================================================
     *
     * 1. AUTHENTICATION vs AUTHORIZATION:
     *    - Authentication = "Who are you?" (Login with username/password)
     *    - Authorization = "What can you do?" (Access control to URLs)
     *
     * 2. SecurityFilterChain:
     *    - Spring Security uses a chain of filters to intercept HTTP requests
     *    - Checks if user is authenticated and authorized for the requested URL
     *
     * 3. requestMatchers():
     *    - Defines URL patterns to match
     *    - Uses Ant-style patterns: ** matches any number of path segments
     *    - Examples:
     *      - "/admin" matches exactly /admin
     *      - "/admin/*" matches /admin/dashboard but not /admin/article/new
     *      - "/admin/**" matches /admin, /admin/dashboard, /admin/article/new, etc.
     *
     * 4. permitAll() vs authenticated():
     *    - permitAll() = no login required
     *    - authenticated() = must be logged in
     *    - hasRole("ADMIN") = must be logged in AND have ADMIN role
     *
     * 5. formLogin():
     *    - Uses HTML form-based authentication
     *    - Spring Security provides default login page or you can customize
     *
     * 6. InMemoryUserDetailsManager:
     *    - Stores users in application memory (RAM)
     *    - Lost when application restarts
     *    - Good for learning, not for production
     *
     * 7. BCryptPasswordEncoder:
     *    - One-way encryption (hashing)
     *    - Cannot be decrypted back to original password
     *    - When user logs in, their password is hashed and compared to stored hash
     *
     * ============================================================================
     * TESTING YOUR SECURITY:
     * ============================================================================
     *
     * 1. Start your application
     * 2. Go to http://localhost:8080/ - should work (public)
     * 3. Try to go to http://localhost:8080/admin - should redirect to login
     * 4. Login with username: admin, password: admin123
     * 5. After login, you should be redirected to /admin dashboard
     * 6. Click logout to test logout functionality
     *
     * ============================================================================
     * CUSTOMIZATION OPTIONS:
     * ============================================================================
     *
     * Want to add more users?
     * Add more UserDetails in userDetailsService():
     *
     * UserDetails user2 = User.builder()
     *     .username("editor")
     *     .password(passwordEncoder().encode("editor123"))
     *     .roles("EDITOR")
     *     .build();
     *
     * return new InMemoryUserDetailsManager(admin, user2);
     *
     * Want custom login page styling?
     * Create templates/login.html and customize it
     *
     * Want to use database for users?
     * - Create User entity
     * - Implement UserDetailsService interface
     * - Load users from database
     * (This is Phase 8.3 - more advanced)
     *
     * ============================================================================
     */
}
