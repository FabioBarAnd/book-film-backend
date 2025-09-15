package com.fabio.book_film.controller;

import com.fabio.book_film.domain.book.Book;
import com.fabio.book_film.domain.book.BookRequestDTO;
import com.fabio.book_film.domain.book.BookResponseDTO;
import com.fabio.book_film.domain.user.User;
import com.fabio.book_film.repositories.BookRepository;
import com.fabio.book_film.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("books")
public class BookController {
    @Autowired
    private BookService bookService;
    @Autowired
    private BookRepository bookRepository;

    @GetMapping
    public List<Book> listBooks(@AuthenticationPrincipal User user) {
        return bookRepository.findByUser(user);
    }

    @PostMapping
    public ResponseEntity<Book> createBook (@RequestBody BookRequestDTO bookRequestDTO, @AuthenticationPrincipal User user) {
        Book book = bookService.createBook(bookRequestDTO, user);
        return ResponseEntity.ok(book);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<BookResponseDTO>> getFilteredBooks(@RequestParam(defaultValue = "0") int page,
                                                                  @RequestParam(defaultValue = "10") int size,
                                                                  @RequestParam(required = false) String name,
                                                                  @RequestParam(required = false) String genre,
                                                                  @RequestParam(required = false) String author,
                                                                  @AuthenticationPrincipal User user) {
        List<BookResponseDTO> books = bookService.getFilteredBooks(name, genre, author, page, size, user);
        return ResponseEntity.ok(books);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable UUID id, @RequestBody Book newBook, @AuthenticationPrincipal User user) {
        Optional<Book> updatedBook = bookService.updateBook(id, newBook, user);

        if (updatedBook.isPresent()) {
            return ResponseEntity.ok(updatedBook.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook (@PathVariable UUID id, @AuthenticationPrincipal User user) {
        bookService.deleteBook(id, user);
        return ResponseEntity.noContent().build();
    }
}
