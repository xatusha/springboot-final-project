package com.student.libraryapp.service;

import com.student.libraryapp.model.Book;
import com.student.libraryapp.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Week 7 - Testing
// I mocked the repository with Mockito so these tests don't need a
// real database - they only test the BookService logic.
@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book sampleBook;

    @BeforeEach
    void setUp() {
        sampleBook = new Book("Clean Code", "Robert C. Martin", "English", true);
        sampleBook.setId(1L);
    }

    @Test
    void getAllBooks_shouldReturnListOfBooks() {
        when(bookRepository.findAll()).thenReturn(List.of(sampleBook));

        List<Book> result = bookService.getAllBooks();

        assertEquals(1, result.size());
        assertEquals("Clean Code", result.get(0).getTitle());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void getBookById_whenBookExists_shouldReturnBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(sampleBook));

        Optional<Book> result = bookService.getBookById(1L);

        assertTrue(result.isPresent());
        assertEquals("Robert C. Martin", result.get().getAuthor());
    }

    @Test
    void getBookById_whenBookDoesNotExist_shouldReturnEmpty() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Book> result = bookService.getBookById(99L);

        assertTrue(result.isEmpty());
        verify(bookRepository).findById(99L);
    }

    @Test
    void addBook_shouldSaveAndReturnBook() {
        Book newBook = new Book("Effective Java", "Joshua Bloch", "English", true);
        when(bookRepository.save(newBook)).thenReturn(newBook);

        Book saved = bookService.addBook(newBook);

        assertNotNull(saved);
        assertEquals("Effective Java", saved.getTitle());
        verify(bookRepository, times(1)).save(newBook);
    }

    @Test
    void deleteBook_shouldCallRepositoryDeleteById() {
        doNothing().when(bookRepository).deleteById(1L);

        bookService.deleteBook(1L);

        verify(bookRepository, times(1)).deleteById(1L);
    }
}
