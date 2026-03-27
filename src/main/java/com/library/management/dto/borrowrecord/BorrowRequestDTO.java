package com.library.management.dto.borrowrecord;

import com.library.management.entity.Book;
import com.library.management.entity.User;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BorrowRequestDTO {

    @NotNull(message = "Book id is required")
    private Long bookId;

}
