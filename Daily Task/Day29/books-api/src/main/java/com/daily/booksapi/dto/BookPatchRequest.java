package com.daily.booksapi.dto;

public record BookPatchRequest(
        String title,
        String author,
        String isbn,
        String category,
        Long authorId
) {
}