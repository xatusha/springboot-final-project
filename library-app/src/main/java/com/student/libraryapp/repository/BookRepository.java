package com.student.libraryapp.repository;

import com.student.libraryapp.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

// Spring Data JPA gives us all the basic CRUD methods for free
public interface BookRepository extends JpaRepository<Book, Long> {
}
