package com.daily.booksapi.model;

public record Book(
        Long id,
        String title,
        String author,
        Long authorId,
        String isbn,
        String category
) {
}