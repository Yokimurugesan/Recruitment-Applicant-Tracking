package com.daily.booksapi.controller;

import com.daily.booksapi.dto.BookResponse;
import com.daily.booksapi.service.BookService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/authors/{authorId}/books",
        produces = {
                MediaType.APPLICATION_JSON_VALUE,
                MediaType.APPLICATION_XML_VALUE
        }
)
public class AuthorBooksController {

    private final BookService bookService;

    public AuthorBooksController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(
            @PathVariable Long authorId) {

        return ResponseEntity.ok(
                bookService.getBooksByAuthorId(authorId));
    }
}