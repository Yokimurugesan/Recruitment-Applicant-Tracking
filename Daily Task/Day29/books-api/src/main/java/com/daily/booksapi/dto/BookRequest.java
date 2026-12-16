package com.daily.booksapi.dto;

public record BookRequest(
        String title,
        String author,
        String isbn,
        String category,
        Long authorId
) {
}