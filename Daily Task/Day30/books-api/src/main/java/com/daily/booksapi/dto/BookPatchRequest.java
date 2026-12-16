package com.daily.booksapi.dto;

import com.daily.booksapi.validation.ValidIsbn;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record BookPatchRequest(

        @Pattern(regexp = ".*\\S.*", message = "Title cannot be blank.")
        @Size(min = 2, max = 150, message = "Title must contain 2 to 150 characters.")
        String title,

        @Pattern(regexp = ".*\\S.*", message = "Author cannot be blank.")
        @Size(min = 2, max = 100, message = "Author must contain 2 to 100 characters.")
        String author,

        @Pattern(regexp = ".*\\S.*", message = "ISBN cannot be blank.")
        @ValidIsbn
        String isbn,

        @Pattern(regexp = ".*\\S.*", message = "Category cannot be blank.")
        @Size(max = 50, message = "Category cannot exceed 50 characters.")
        String category,

        @Positive(message = "Author ID must be positive.")
        Long authorId
) {
}