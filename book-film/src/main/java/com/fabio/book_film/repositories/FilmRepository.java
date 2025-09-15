package com.fabio.book_film.repositories;

import com.fabio.book_film.domain.book.Book;
import com.fabio.book_film.domain.film.Film;
import com.fabio.book_film.domain.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FilmRepository extends JpaRepository<Film, UUID> {
    @Query("SELECT f FROM Film f WHERE f.user = :user " +
            "AND (:name = '' OR lower(f.name) LIKE lower(concat('%', :name, '%')))" +
            "AND (:genre = '' OR lower(f.genre) LIKE lower(concat('%', :genre, '%')))")
    Page<Film> findFilteredFilms(@Param("name") String name,
                                 @Param("genre") String genre,
                                 @Param("user") User user,
                                 Pageable pageable);

    List<Film> findByUser(User user);

    Optional<Film> findByIdAndUser(UUID id, User user);
}
