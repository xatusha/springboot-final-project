package com.student.libraryapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

// This is my final project for the Spring Boot course.
// It's a small Library Management app that touches all the topics
// we covered from week 7 to week 14 (testing, security, i18n, caching,
// actuator, scheduling, docker).
@SpringBootApplication
@EnableCaching   // Week 10 - caching
@EnableScheduling // Week 12 - scheduled task
public class LibraryAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryAppApplication.class, args);
    }

}
