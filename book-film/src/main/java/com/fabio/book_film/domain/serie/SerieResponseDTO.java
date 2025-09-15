package com.fabio.book_film.domain.serie;

import com.fabio.book_film.domain.midia.StatusType;

import java.util.UUID;

public record SerieResponseDTO(UUID id,
                               String name,
                               String genre,
                               StatusType statusType,
                               int score,
                               String description,
                               String season,
                               String inicialMonth,
                               String endMonth
                              ){
    public SerieResponseDTO(Serie serie) {
        this(serie.getId(), serie.getName(), serie.getGenre(), serie.getStatusType(), serie.getScore(), serie.getDescription(), serie.getSeason(), serie.getInicialMonth(), serie.getEndMonth());
    }
}
