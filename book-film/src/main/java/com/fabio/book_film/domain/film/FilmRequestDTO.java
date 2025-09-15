package com.fabio.book_film.domain.film;

import com.fabio.book_film.domain.midia.StatusType;

public record FilmRequestDTO(String name,
                             String genre,
                             StatusType statusType,
                             int score,
                             String description,
                             String duration,
                             String month
                             ) {
}
