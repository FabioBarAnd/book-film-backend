package com.fabio.book_film.repositories;

import com.fabio.book_film.domain.book.Book;
import com.fabio.book_film.domain.serie.Serie;
import com.fabio.book_film.domain.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SerieRepository extends JpaRepository<Serie, UUID> {
    @Query("SELECT s FROM Serie s WHERE s.user = :user " +
            "AND (:name = '' OR lower(s.name) LIKE lower(concat('%', :name, '%')))" +
            "AND (:genre = '' OR lower(s.genre) LIKE lower(concat('%', :genre, '%')))")
    Page<Serie> findFilteredSeries(@Param("name") String name,
                                   @Param("genre") String genre,
                                   @Param("user") User user,
                                   Pageable pageable);

    List<Serie> findByUser(User user);

    Optional<Serie> findByIdAndUser(UUID id, User user);
}
