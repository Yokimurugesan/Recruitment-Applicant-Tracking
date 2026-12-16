package com.daily.booksapi.dto;

import com.daily.booksapi.validation.ValidIsbn;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record BookRequest(

        @NotBlank(message = "Title is required.")
        @Size(min = 2, max = 150, message = "Title must contain 2 to 150 characters.")
        String title,

        @NotBlank(message = "Author is required.")
        @Size(min = 2, max = 100, message = "Author must contain 2 to 100 characters.")
        String author,

        @NotBlank(message = "ISBN is required.")
        @ValidIsbn
        String isbn,

        @NotBlank(message = "Category is required.")
        @Size(max = 50, message = "Category cannot exceed 50 characters.")
        String category,

        @Positive(message = "Author ID must be positive.")
        Long authorId
) {
}