package com.fabio.book_film.domain.serie;

import com.fabio.book_film.domain.midia.StatusType;

public record SerieRequestDTO(String name,
                              String genre,
                              StatusType statusType,
                              int score,
                              String description,
                              String season,
                              String inicialMonth,
                              String endMonth
                             ) {
}
