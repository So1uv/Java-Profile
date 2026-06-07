package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST контролер для управління книгами бібліотеки.
 *
 * Маршрути:
 *   GET    /books       — отримати всі книги
 *   POST   /books       — додати нову книгу
 *   GET    /books/{id}  — отримати книгу за id
 *   DELETE /books/{id}  — видалити книгу за id
 */
@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    /**
     * Отримати список всіх книг.
     * GET /books
     */
    @GetMapping
    public ResponseEntity<List<Book>> getBooks() {
        List<Book> books = service.getAllBooks();
        return ResponseEntity.ok(books);
    }

    /**
     * Додати нову книгу.
     * POST /books
     * Body: { "title": "...", "author": "..." }
     */
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = service.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    /**
     * Отримати книгу за ідентифікатором.
     * GET /books/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Long id) {
        Book book = service.getBookById(id);
        if (book == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(book);
    }

    /**
     * Видалити книгу за ідентифікатором.
     * DELETE /books/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        Book book = service.getBookById(id);
        if (book == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
