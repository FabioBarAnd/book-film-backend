package com.fabio.book_film.service;

import com.fabio.book_film.domain.book.Book;
import com.fabio.book_film.domain.film.Film;
import com.fabio.book_film.domain.film.FilmRequestDTO;
import com.fabio.book_film.domain.film.FilmResponseDTO;
import com.fabio.book_film.domain.user.User;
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
public class FilmService {
    @Autowired
    private FilmRepository filmRepository;

    public Film createFilm(FilmRequestDTO data, User user) {
        Film newFilm = new Film();
        newFilm.setName(data.name());
        newFilm.setGenre(data.genre());
        newFilm.setStatusType(data.statusType());
        newFilm.setScore(data.score());
        newFilm.setDescription(data.description());
        newFilm.setDuration(data.duration());
        newFilm.setMonth(data.month());
        newFilm.setUser(user);
        filmRepository.save(newFilm);
        return newFilm;
    }

    public List<FilmResponseDTO> getFilteredFilms(String name, String genre, int page, int size, User user) {
        name = (name == null) ? "" : name;
        genre = (genre == null) ? "" : genre;

        Pageable pageable = PageRequest.of(page, size);
        Page<Film> films = this.filmRepository.findFilteredFilms(name, genre, user, pageable);
        return films.map(film -> new FilmResponseDTO(
                film.getId(),
                film.getName(),
                film.getGenre(),
                film.getStatusType(),
                film.getScore(),
                film.getDescription(),
                film.getDuration(),
                film.getMonth()
        )).stream().toList();
    }

    public Optional<Film> updateFilm(UUID id, Film newFilm, User user) {
        return filmRepository.findByIdAndUser(id, user)
                .map(film -> {
                    film.setName(newFilm.getName());
                    film.setGenre(newFilm.getGenre());
                    film.setStatusType(newFilm.getStatusType());
                    film.setScore(newFilm.getScore());
                    film.setDescription(newFilm.getDescription());
                    film.setDuration(newFilm.getDuration());
                    film.setMonth(newFilm.getMonth());

                    return filmRepository.save(film);
                });
    }

    public void deleteFilm(UUID id, User user) {
        var filmOptional = filmRepository.findByIdAndUser(id, user);
        if (filmOptional.isPresent()) {
            filmRepository.delete(filmOptional.get());
        } else {
            throw new RuntimeException("Filme não encontrado ou você não tem permissão para excluí-lo.");
        }
    }
}
