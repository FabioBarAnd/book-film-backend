package com.fabio.book_film.domain.book;

import com.fabio.book_film.domain.midia.StatusType;

public record BookRequestDTO(String name,
                             String genre,
                             StatusType statusType,
                             int score,
                             String description,
                             String author,
                             String inicialMonth,
                             String endMonth,
                             String publisher
                            ) {
}
