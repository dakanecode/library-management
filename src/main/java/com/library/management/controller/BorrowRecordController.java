package com.library.management.controller;

import com.library.management.dto.borrowrecord.BorrowResponseDTO;
import com.library.management.service.BorrowRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/v1/borrow")
@RequiredArgsConstructor
public class BorrowRecordController {
    private final BorrowRecordService borrowRecordService;


    @PostMapping("/{userId}/borrow/{bookId}")
    public ResponseEntity<BorrowResponseDTO> borrowBook(
            @PathVariable Long userId,
            @PathVariable Long bookId
    ){
        return new ResponseEntity<>(borrowRecordService.borrowBook(userId,bookId), HttpStatus.OK);
    }
    @PutMapping("/{userId}/return/{bookId}")
    public ResponseEntity<BorrowResponseDTO> returnBook(
            @PathVariable Long userId,
            @PathVariable Long bookId
    ){
        return new ResponseEntity<>(borrowRecordService.returnBook(userId,bookId),HttpStatus.OK);
    }


}
