package com.student.libraryapp.service;

import com.student.libraryapp.model.Book;
import com.student.libraryapp.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private static final Logger logger = LoggerFactory.getLogger(BookService.class);

    private final BookRepository bookRepository;

    // constructor injection (recommended over @Autowired on fields)
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Week 10 - Caching option: result is cached under "books" cache name.
    // If you call this twice in a row, the second call will NOT hit the
    // database - watch the console log to see the difference.
    @Cacheable("books")
    public List<Book> getAllBooks() {
        logger.info(">>> Fetching books from the DATABASE (this should NOT print every time!)");
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // whenever we add/update/delete a book, the cache is no longer valid,
    // so we evict it here
    @CacheEvict(value = "books", allEntries = true)
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @CacheEvict(value = "books", allEntries = true)
    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    @CacheEvict(value = "books", allEntries = true)
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}
