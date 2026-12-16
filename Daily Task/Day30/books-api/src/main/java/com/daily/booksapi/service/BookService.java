package com.daily.booksapi.service;

import com.daily.booksapi.dto.BookPatchRequest;
import com.daily.booksapi.dto.BookRequest;
import com.daily.booksapi.dto.BookResponse;
import com.daily.booksapi.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public List<BookResponse> getAllBooks(
            String title, String author, String category) {

        return books.values().stream()
                .filter(book -> matches(book.title(), title))
                .filter(book -> matches(book.author(), author))
                .filter(book -> matches(book.category(), category))
                .map(this::toResponse)
                .toList();
    }

    public List<BookResponse> getBooksByAuthorId(Long authorId) {
        return books.values().stream()
                .filter(book -> authorId.equals(book.authorId()))
                .map(this::toResponse)
                .toList();
    }

    public BookResponse getBookById(Long id) {
        return toResponse(findBook(id));
    }

    public BookResponse createBook(BookRequest request) {
        validateRequest(request);

        Long id = idGenerator.incrementAndGet();

        Book book = new Book(
                id,
                request.title(),
                request.author(),
                request.authorId(),
                request.isbn(),
                request.category()
        );

        books.put(id, book);
        return toResponse(book);
    }

    public BookResponse updateBook(Long id, BookRequest request) {
        validateRequest(request);
        findBook(id);

        Book updatedBook = new Book(
                id,
                request.title(),
                request.author(),
                request.authorId(),
                request.isbn(),
                request.category()
        );

        books.put(id, updatedBook);
        return toResponse(updatedBook);
    }

    public BookResponse patchBook(Long id, BookPatchRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("PATCH request body is required.");
        }

        Book existing = findBook(id);

        Book updated = new Book(
                id,
                choose(request.title(), existing.title(), "title"),
                choose(request.author(), existing.author(), "author"),
                request.authorId() == null
                        ? existing.authorId() : request.authorId(),
                choose(request.isbn(), existing.isbn(), "isbn"),
                choose(request.category(), existing.category(), "category")
        );

        if (updated.authorId() != null && updated.authorId() <= 0) {
            throw new IllegalArgumentException("Author ID must be positive.");
        }

        books.put(id, updated);
        return toResponse(updated);
    }

    public void deleteBook(Long id) {
        if (books.remove(id) == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
    }

    private Book findBook(Long id) {
        Book book = books.get(id);

        if (book == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Book not found: " + id);
        }

        return book;
    }

    private String choose(String newValue, String oldValue, String field) {
        if (newValue == null) {
            return oldValue;
        }

        if (newValue.isBlank()) {
            throw new IllegalArgumentException(field + " cannot be blank.");
        }

        return newValue;
    }

    private boolean matches(String value, String filter) {
        return filter == null || filter.isBlank()
                || (value != null &&
                value.toLowerCase().contains(filter.toLowerCase()));
    }

    private void validateRequest(BookRequest request) {
        if (request == null ||
                request.title() == null || request.title().isBlank() ||
                request.author() == null || request.author().isBlank() ||
                request.isbn() == null || request.isbn().isBlank() ||
                request.category() == null || request.category().isBlank()) {

            throw new IllegalArgumentException(
                    "Title, author, ISBN and category are required.");
        }

        if (request.authorId() != null && request.authorId() <= 0) {
            throw new IllegalArgumentException("Author ID must be positive.");
        }
    }

    private BookResponse toResponse(Book book) {
        return new BookResponse(
                book.id(),
                book.title(),
                book.author(),
                book.authorId(),
                book.isbn(),
                book.category()
        );
    }
}