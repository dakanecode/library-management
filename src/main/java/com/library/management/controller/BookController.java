package com.library.management.controller;

import com.library.management.dto.book.BookRequestDTO;
import com.library.management.dto.book.BookResponseDTO;
import com.library.management.entity.Book;
import com.library.management.entity.User;

import com.library.management.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {

        private final BookService bookService;

        // add a new book
        @PostMapping
        public ResponseEntity<BookResponseDTO> addBook(@Valid @RequestBody BookRequestDTO request){
                return new ResponseEntity<>(bookService.addBook(request), HttpStatus.CREATED);
        }
        @GetMapping
        public ResponseEntity<List<BookResponseDTO>> getAllBooks(){
                return new ResponseEntity<>(bookService.getAllBooks(), HttpStatus.OK);
        }
        @GetMapping("/{id}")
        public ResponseEntity<BookResponseDTO> getBookById(@PathVariable Long id){
                return new ResponseEntity<>(bookService.getBookById(id), HttpStatus.OK);
        }
        @PutMapping("/{id}")
        public ResponseEntity<BookResponseDTO> updateBook(
                @PathVariable Long id,
                @Valid @RequestBody BookRequestDTO request
        ){
                return new ResponseEntity<>(bookService.updateBook(id, request), HttpStatus.OK);
        }
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteBook(@PathVariable Long id){
                bookService.deleteBook(id);
                return ResponseEntity.noContent().build();
        }
        @GetMapping("/book/{isbn}")
        public ResponseEntity<BookResponseDTO> findBookByIsbn(@PathVariable String isbn){
                return new ResponseEntity<>(bookService.findBookByIsbn(isbn),HttpStatus.OK);
        }
        @GetMapping("/author/{author}")
        public ResponseEntity<List<BookResponseDTO>> findBooksByAuthor(@PathVariable String author){
                return new ResponseEntity<>(bookService.findBooksByAuthor(author),HttpStatus.OK);
        }
        @GetMapping("/available")
        public ResponseEntity<List<BookResponseDTO>> getAvailableBooks(){
                return new ResponseEntity<>(bookService.getAvailableBooks(),HttpStatus.OK);
        }
        @PutMapping("/{id}/quantity")
        public ResponseEntity<BookResponseDTO>updateBookQuantity(
                @PathVariable Long id,
                @RequestParam  int quantity
        ){
                return new ResponseEntity<>(bookService.updateBookQuantity(id,quantity), HttpStatus.OK);
        }






}
