package com.fabio.book_film.domain.book;

import com.fabio.book_film.domain.midia.StatusType;

import java.util.UUID;

public record BookResponseDTO(UUID id,
                              String name,
                              String genre,
                              StatusType statusType,
                              int score,
                              String description,
                              String author,
                              String inicialMonth,
                              String endMonth,
                              String publisher) {
    public BookResponseDTO(Book book) {
        this(book.getId(), book.getName(), book.getGenre(), book.getStatusType(), book.getScore(), book.getDescription(), book.getAuthor(), book.getInicialMonth(), book.getEndMonth(), book.getPublisher());
    }
}
