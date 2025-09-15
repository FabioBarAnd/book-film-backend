package com.fabio.book_film.domain.film;

import com.fabio.book_film.domain.midia.StatusType;

import java.util.UUID;

public record FilmResponseDTO(UUID id,
                              String name,
                              String genre,
                              StatusType statusType,
                              int score,
                              String description,
                              String duration,
                              String month) {
    public FilmResponseDTO(Film film) {
        this(film.getId(), film.getName(), film.getGenre(), film.getStatusType(), film.getScore(), film.getDescription(), film.getDuration(), film.getMonth());
    }
}
