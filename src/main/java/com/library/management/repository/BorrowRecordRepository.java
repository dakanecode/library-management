package com.library.management.repository;


import com.library.management.entity.Book;
import com.library.management.entity.BorrowRecord;
import com.library.management.entity.User;
import com.library.management.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    // Find all borrow records by user?
    List<BorrowRecord> findByUserId(Long userId);

    // Find active borrows? (status = BORROWED)
    List<BorrowRecord> findByStatus(Status status);

    // Check if user already borrowed a specific book?
    boolean existsByUserAndBookAndStatus(User user, Book book, Status status);
    Optional<BorrowRecord> findByUserAndBookAndStatus(User user, Book book, Status status);




}
