package com.library.management.dto.book;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookResponseDTO {
    private Long id;
    private String title;
    private String author;
    private String genre;
    private String isbn;
    private Integer totalCopies;
    private Integer availableCopies;
    private LocalDateTime createdAt;
}
