package com.fabio.book_film.service;

import com.fabio.book_film.domain.film.Film;
import com.fabio.book_film.domain.serie.Serie;
import com.fabio.book_film.domain.serie.SerieRequestDTO;
import com.fabio.book_film.domain.serie.SerieResponseDTO;
import com.fabio.book_film.domain.user.User;
import com.fabio.book_film.repositories.SerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SerieService {
    @Autowired
    private SerieRepository serieRepository;

    public Serie createSerie(SerieRequestDTO data, User user) {
        Serie newSerie = new Serie();

        newSerie.setName(data.name());
        newSerie.setGenre(data.genre());
        newSerie.setStatusType(data.statusType());
        newSerie.setScore(data.score());
        newSerie.setDescription(data.description());
        newSerie.setSeason(data.season());
        newSerie.setInicialMonth(data.inicialMonth());
        newSerie.setEndMonth(data.endMonth());
        newSerie.setUser(user);
        serieRepository.save(newSerie);
        return newSerie;
    }

    public List<SerieResponseDTO> getFilteredSeries(String name, String genre, int page, int size, User user) {
        name = (name == null) ? "" : name;
        genre = (genre == null) ? "" : genre;

        Pageable pageable = PageRequest.of(page, size);
        Page<Serie> series = this.serieRepository.findFilteredSeries(name, genre, user, pageable);
        return series.map(serie -> new SerieResponseDTO(
                serie.getId(),
                serie.getName(),
                serie.getGenre(),
                serie.getStatusType(),
                serie.getScore(),
                serie.getDescription(),
                serie.getSeason(),
                serie.getInicialMonth(),
                serie.getEndMonth()
        )).stream().toList();
    }

    public Optional<Serie> updateSerie(UUID id, Serie newSerie, User user) {
        return serieRepository.findByIdAndUser(id, user)
                .map(serie -> {
                    serie.setName(newSerie.getName());
                    serie.setGenre(newSerie.getGenre());
                    serie.setStatusType(newSerie.getStatusType());
                    serie.setScore(newSerie.getScore());
                    serie.setDescription(newSerie.getDescription());
                    serie.setSeason(newSerie.getSeason());
                    serie.setInicialMonth(newSerie.getInicialMonth());
                    serie.setEndMonth(newSerie.getEndMonth());

                    return serieRepository.save(serie);
                });
    }

    public void deleteSerie(UUID id, User user) {
        var serieOptional = serieRepository.findByIdAndUser(id, user);
        if (serieOptional.isPresent()) {
            serieRepository.delete(serieOptional.get());
        } else {
            throw new RuntimeException("Série não encontrada ou você não tem permissão para excluí-la.");
        }
    }
}
