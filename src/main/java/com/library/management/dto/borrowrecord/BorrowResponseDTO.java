package com.library.management.dto.borrowrecord;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BorrowResponseDTO {
    private Long id;
    private Long bookId;
    private String bookTitle;

    private Long userId;
    private String userName;

    private LocalDate borrowDate;
    private LocalDate returnDate;

    private String status;
    private LocalDateTime createdAt;

}
