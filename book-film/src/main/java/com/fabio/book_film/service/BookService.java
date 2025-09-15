package com.fabio.book_film.service;

import com.fabio.book_film.domain.book.Book;
import com.fabio.book_film.domain.book.BookRequestDTO;
import com.fabio.book_film.domain.book.BookResponseDTO;
import com.fabio.book_film.domain.user.User;
import com.fabio.book_film.repositories.BookRepository;
import com.fabio.book_film.repositories.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public Book createBook(BookRequestDTO data, User user) {
        Book newBook = new Book();

        newBook.setName(data.name());
        newBook.setGenre(data.genre());
        newBook.setStatusType(data.statusType());
        newBook.setScore(data.score());
        newBook.setDescription(data.description());
        newBook.setAuthor(data.author());
        newBook.setInicialMonth(data.inicialMonth());
        newBook.setEndMonth(data.endMonth());
        newBook.setPublisher(data.publisher());
        newBook.setUser(user);
        bookRepository.save(newBook);
        return newBook;
    }

    public List<BookResponseDTO> getFilteredBooks(String name, String genre, String author, int page, int size, User user) {
        name = (name == null) ? "" : name;
        genre = (genre == null) ? "" : genre;
        author = (author == null) ? "" : author;

        Pageable pageable = PageRequest.of(page, size);
        Page<Book> books = this.bookRepository.findFilteredBooks(name, genre, author, user, pageable);
        return books.map(book -> new BookResponseDTO(
                book.getId(),
                book.getName(),
                book.getGenre(),
                book.getStatusType(),
                book.getScore(),
                book.getDescription(),
                book.getAuthor(),
                book.getInicialMonth(),
                book.getEndMonth(),
                book.getPublisher()
        )).stream().toList();
    }

    public Optional<Book> updateBook(UUID id, Book newBook, User user) {
        // Busca o livro pelo ID e pelo usuário (apenas livros do usuário logado)
        return bookRepository.findByIdAndUser(id, user)
                .map(book -> {
                    book.setName(newBook.getName());
                    book.setGenre(newBook.getGenre());
                    book.setStatusType(newBook.getStatusType());
                    book.setScore(newBook.getScore());
                    book.setDescription(newBook.getDescription());
                    book.setAuthor(newBook.getAuthor());
                    book.setInicialMonth(newBook.getInicialMonth());
                    book.setEndMonth(newBook.getEndMonth());
                    book.setPublisher(newBook.getPublisher());

                    return bookRepository.save(book);
                });
    }

    public void deleteBook(UUID id, User user) {
        // Se o livro não pertencer a ele, o Optional estará vazio.
        var bookOptional = bookRepository.findByIdAndUser(id, user);
        // Verifica se o livro foi encontrado
        if (bookOptional.isPresent()) {
            bookRepository.delete(bookOptional.get());
        } else {
            throw new RuntimeException("Livro não encontrado ou você não tem permissão para excluí-lo.");
        }
    }
}
