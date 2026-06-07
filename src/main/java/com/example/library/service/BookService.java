package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Сервісний шар з імітацією повільних операцій.
 *
 * Варіант 6: штучна затримка додана для демонстрації впливу
 * повільних операцій на CPU usage, thread activity та загальний
 * час відповіді системи при профілюванні через VisualVM.
 */
@Service
public class BookService {

    // Затримка у мілісекундах (200 мс — імітація повільного зовнішнього виклику)
    private static final long ARTIFICIAL_DELAY_MS = 200;

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    /**
     * Отримання всіх книг зі штучною затримкою.
     * Затримка імітує, наприклад, звернення до зовнішнього сервісу або повільний запит.
     */
    public List<Book> getAllBooks() {
        simulateSlowOperation("getAllBooks");
        return repository.findAll();
    }

    /**
     * Додавання нової книги зі штучною затримкою.
     * Затримка імітує повільну валідацію або збагачення даних.
     */
    public Book addBook(Book book) {
        simulateSlowOperation("addBook");
        return repository.save(book);
    }

    /**
     * Пошук книги за ідентифікатором зі штучною затримкою.
     * Затримка імітує кеш-міс або повільний запит до бази даних.
     */
    public Book getBookById(Long id) {
        simulateSlowOperation("getBookById");
        return repository.findById(id).orElse(null);
    }

    /**
     * Метод імітації повільної операції.
     *
     * Призначення: під час профілювання в VisualVM метод буде чітко
     * видний у стеку викликів та займатиме значну частку CPU часу
     * у режимі blocking (стан TIMED_WAITING потоку).
     *
     * @param operationName назва операції для логування
     */
    private void simulateSlowOperation(String operationName) {
        System.out.println("[DELAY] Початок операції: " + operationName
                + " | Потік: " + Thread.currentThread().getName()
                + " | Час: " + System.currentTimeMillis());
        try {
            Thread.sleep(ARTIFICIAL_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("[DELAY] Операцію перервано: " + operationName);
        }
        System.out.println("[DELAY] Завершення операції: " + operationName
                + " | Затримка: " + ARTIFICIAL_DELAY_MS + " мс");
    }
}
