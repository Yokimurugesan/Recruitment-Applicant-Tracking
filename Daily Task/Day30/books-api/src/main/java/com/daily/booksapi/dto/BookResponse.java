package com.daily.booksapi.dto;

public record BookResponse(
        Long id,
        String title,
        String author,
        Long authorId,
        String isbn,
        String category
) {
}