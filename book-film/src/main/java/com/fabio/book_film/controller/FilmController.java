package com.fabio.book_film.controller;

import com.fabio.book_film.domain.book.Book;
import com.fabio.book_film.domain.film.Film;
import com.fabio.book_film.domain.film.FilmRequestDTO;
import com.fabio.book_film.domain.film.FilmResponseDTO;
import com.fabio.book_film.domain.user.User;
import com.fabio.book_film.repositories.FilmRepository;
import com.fabio.book_film.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("films")
public class FilmController {
    @Autowired
    private FilmService filmService;
    @Autowired
    private FilmRepository filmRepository;

    @GetMapping
    public List<Film> listFilms(@AuthenticationPrincipal User user) {
        return filmRepository.findByUser(user);
    }

    @PostMapping
    public ResponseEntity<Film> createFilm(@RequestBody FilmRequestDTO filmRequestDTO, @AuthenticationPrincipal User user) {
        Film film = filmService.createFilm(filmRequestDTO, user);
        return ResponseEntity.ok(film);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<FilmResponseDTO>> getFilteredFilms(@RequestParam(defaultValue = "0") int page,
                                                                  @RequestParam(defaultValue = "10") int size,
                                                                  @RequestParam(required = false) String name,
                                                                  @RequestParam(required = false) String genre,
                                                                  @AuthenticationPrincipal User user) {
        List<FilmResponseDTO> films = filmService.getFilteredFilms(name, genre, page, size, user);
        return ResponseEntity.ok(films);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Film> updateFilm(@PathVariable UUID id, @RequestBody Film newFilm, @AuthenticationPrincipal User user) {
        Optional<Film> updatedFilm = filmService.updateFilm(id, newFilm, user);

        if (updatedFilm.isPresent()) {
            return ResponseEntity.ok(updatedFilm.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook (@PathVariable UUID id, @AuthenticationPrincipal User user) {
        filmService.deleteFilm(id, user);
        return ResponseEntity.noContent().build();
    }
}
