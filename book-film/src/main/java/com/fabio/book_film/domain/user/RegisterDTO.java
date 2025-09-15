package com.fabio.book_film.domain.user;

public record RegisterDTO(String userName, String password, String email, String dataNasc, UserRole role) {
}
