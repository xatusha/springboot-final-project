package com.student.libraryapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

// Week 8 - Security
// Two demo users, one normal (USER) and one admin (ADMIN).
// Passwords are encoded with BCrypt like the assignment asks.
@Configuration
@EnableWebSecurity
@EnableMethodSecurity // so @PreAuthorize works on the REST controller
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // NOTE: using in-memory users to keep this project simple for the
    // assignment. In a real app these would come from the database.
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails student = User.builder()
                .username("student")
                .password(passwordEncoder.encode("student123"))
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("ADMIN", "USER")
                .build();

        return new InMemoryUserDetailsManager(student, admin);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // public pages
                .requestMatchers("/", "/home", "/css/**", "/js/**", "/webjars/**",
                        "/h2-console/**", "/actuator/health", "/error").permitAll()
                // only admins can add/edit/delete books
                .requestMatchers("/books/new", "/books/save", "/books/edit/**", "/books/delete/**")
                    .hasRole("ADMIN")
                // any logged in user (student or admin) can view the book list
                .requestMatchers("/books/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/api/books/**").hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated()
            )
            // form login for the browser (Thymeleaf pages)
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/books", true)
                .permitAll()
            )
            // basic auth too, so the REST endpoints under /api can be
            // called with curl/Postman like the assignment asks
            .httpBasic(Customizer.withDefaults())
            .logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
            )
            // allow h2-console (frames) and skip CSRF for it + the api,
            // simplest way to make the H2 console work in a demo project
            .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**", "/api/**"))
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }
}
