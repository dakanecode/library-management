package com.library.management.dto.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookRequestDTO {
    @NotBlank(message = "Book title is required")
    private String title;

    @NotBlank(message = "Book author is required")
    private String author;

    @NotBlank(message = "Book genre is required")
    private String genre;

    @NotBlank(message = "Book isbn number is required")
    private String isbn;

    @NotNull(message = "Total copies of a book is required")
    private Integer totalCopies;

    @NotNull(message = "Available copies are required")
    private Integer availableCopies;

}
