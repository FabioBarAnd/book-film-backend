package com.fabio.book_film.domain.midia;

import com.fabio.book_film.domain.user.User;
import jakarta.persistence.*;

import java.util.UUID;

@MappedSuperclass
public class Midia {
    @Id
    @GeneratedValue
    private UUID id;
    private String name;
    private String genre;
    private StatusType statusType;
    private int score;
    private String description;
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private User user;

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public StatusType getStatusType() { return statusType; }
    public void setStatusType(StatusType statusType) { this.statusType = statusType; }

    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
