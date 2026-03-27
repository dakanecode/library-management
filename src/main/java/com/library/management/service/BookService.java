package com.library.management.service;

import com.library.management.dto.book.BookRequestDTO;
import com.library.management.dto.book.BookResponseDTO;
import com.library.management.entity.Book;
import com.library.management.exception.IsbnAlreadyExistsException;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.repository.BookRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    // add a book
    public BookResponseDTO addBook(BookRequestDTO request){
        // check if book exists
        if(bookRepository.existsByIsbn(request.getIsbn())){
            throw new IsbnAlreadyExistsException("ISBN " + request.getIsbn() + " already exists");
        }

        // create a book:
        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .genre(request.getGenre())
                .isbn(request.getIsbn())
                .totalCopies(request.getTotalCopies())
                .availableCopies(request.getTotalCopies()) // all copies available on add
                .build();

        Book saved = bookRepository.save(book);

        return mapToResponseDTO(saved);

    }

    // get book by id
    public BookResponseDTO getBookById(Long id){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with id: " + id + " not found"));
        return mapToResponseDTO(book);
    }

    // find all books
    public List<BookResponseDTO> getAllBooks(){
        return bookRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // update book
    public BookResponseDTO updateBook(Long id, BookRequestDTO request){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with id: " + id + " does not exist"));
        // check ISBN uniqueness if changes
        if(!book.getIsbn().equals(request.getIsbn()) &&
                bookRepository.existsByIsbn(request.getIsbn())){
            throw new IsbnAlreadyExistsException("Book is ISBN " + request.getIsbn() +
                    " already exists");
        }
        // handle copies logic
        int oldTotal = book.getTotalCopies();  // 10
        int newTotal = request.getTotalCopies(); // 15
        int difference = newTotal - oldTotal;  // 5

        int newAvailable = book.getAvailableCopies() + difference;
        if(newAvailable < 0 ){
            throw new IllegalArgumentException("Available copies cannot be negative");
        }

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setIsbn(request.getIsbn());
        book.setTotalCopies(request.getTotalCopies());
        book.setAvailableCopies(newAvailable);

        Book saved = bookRepository.save(book);
        return mapToResponseDTO(saved);
    }
    // delete book
    public void deleteBook(Long id){
        Book book= bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with " + id + " not found"));
        bookRepository.delete(book);
    }

    // findBookByIsbn
    public BookResponseDTO findBookByIsbn(String isbn){
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("Book with isbn: " + isbn
                + " not found"));
        return mapToResponseDTO(book);
    }

    // findBooksByAuthor() --- List of books by one autohr
    public List<BookResponseDTO> findBooksByAuthor(String author){
        return bookRepository.findByAuthor(author)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // getAvailableBooks() --- List of books available by author
    public List<BookResponseDTO> getAvailableBooks() {

       return bookRepository.findByAvailableCopiesGreaterThan(0)
               .stream()
               .map(this::mapToResponseDTO)
               .collect(Collectors.toList());
    }
    // update quantity
    public BookResponseDTO updateBookQuantity(Long id,int quantity){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with id " +
                        id + " not found"));

        int newTotal = book.getTotalCopies() + quantity;
        int newAvailable = book.getAvailableCopies() + quantity;

        if (newTotal < 0) {
            throw new IllegalArgumentException("Total copies cannot be negative");
        }
        if (newAvailable < 0) {
            throw new IllegalArgumentException("Available copies cannot be negative");
        }
        book.setTotalCopies(newTotal);
        book.setAvailableCopies(newAvailable);

        return mapToResponseDTO(bookRepository.save(book));
    }
    // helper function
    private BookResponseDTO mapToResponseDTO(Book book) {
        return BookResponseDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .genre(book.getGenre())
                .isbn(book.getIsbn())
                .totalCopies(book.getTotalCopies())
                .availableCopies(book.getAvailableCopies())
                .createdAt(book.getCreatedAt())
                .build();
    }
}
