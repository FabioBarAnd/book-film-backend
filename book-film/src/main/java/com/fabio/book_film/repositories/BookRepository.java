package com.fabio.book_film.repositories;

import com.fabio.book_film.domain.book.Book;
import com.fabio.book_film.domain.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, UUID> {
    @Query("SELECT b FROM Book b WHERE b.user = :user " +
            "AND (:name = '' OR lower(b.name) LIKE lower(concat('%', :name, '%'))) " +
            "AND (:genre = '' OR lower(b.genre) LIKE lower(concat('%', :genre, '%'))) " +
            "AND (:author = '' OR lower(b.author) LIKE lower(concat('%', :author, '%')))")
    Page<Book> findFilteredBooks(@Param("name") String name,
                                 @Param("genre") String genre,
                                 @Param("author") String author,
                                 @Param("user") User user,
                                 Pageable pageable);

    List<Book> findByUser(User user);

    Optional<Book> findByIdAndUser(UUID id, User user);
}
