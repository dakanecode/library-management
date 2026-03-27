package com.library.management.service;


import com.library.management.dto.borrowrecord.BorrowResponseDTO;
import com.library.management.entity.Book;
import com.library.management.entity.BorrowRecord;
import com.library.management.entity.User;
import com.library.management.enums.Status;
import com.library.management.exception.AlreadyBorrowedException;

import com.library.management.exception.ResourceNotFoundException;
import com.library.management.repository.BookRepository;
import com.library.management.repository.BorrowRecordRepository;
import com.library.management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class BorrowRecordService {
    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    // User wants to borrow a book
    public BorrowResponseDTO borrowBook(Long userId, Long bookId){
        // check if usr is available
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("user not found"));
        // check if book is available
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("book no found"));
            // check if there are available copies:
        if(book.getAvailableCopies() <= 0){
            throw new IllegalArgumentException("No available copies for this book");
        }
        // check if user already borrowed and has not returned a book
        if(borrowRecordRepository.existsByUserAndBookAndStatus(user,book, Status.BORROWED)){
            throw new AlreadyBorrowedException("You have already borrowed this book");
        }
        // decrement available copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        // create borrow record
        BorrowRecord borrowRecord = BorrowRecord.builder()
                .user(user)
                .book(book)
                .status(Status.BORROWED)
                .build();

        BorrowRecord saved = borrowRecordRepository.save(borrowRecord);
        return mapToResponseDTO(saved);

    }
    public BorrowResponseDTO returnBook(Long userId, Long bookId){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("user not found"));
        // check if book is available
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("book no found"));

        // find the active borrow record
        BorrowRecord borrowRecord = borrowRecordRepository
                .findByUserAndBookAndStatus(user, book, Status.BORROWED)
                .orElseThrow(() -> new ResourceNotFoundException("No active borrow record found for this book"));
        // update the record
        borrowRecord.setStatus(Status.RETURNED);
        borrowRecord.setReturnDate(LocalDate.now());
        // increment available copies
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);
        BorrowRecord saved = borrowRecordRepository.save(borrowRecord);
        return mapToResponseDTO(saved);
    }
    private BorrowResponseDTO mapToResponseDTO(BorrowRecord borrowRecord){
        return BorrowResponseDTO.builder()
                .id(borrowRecord.getId())
                .userName(borrowRecord.getUser().getFirstName() + " " + borrowRecord.getUser().getLastName())
                .bookId(borrowRecord.getBook().getId())
                .userId(borrowRecord.getUser().getId())
                .bookTitle(borrowRecord.getBook().getTitle())
                .borrowDate(borrowRecord.getBorrowDate())
                .returnDate(borrowRecord.getReturnDate())
                .status(borrowRecord.getStatus().name())
                .createdAt(borrowRecord.getCreatedAt())
                .build();
    }

}
