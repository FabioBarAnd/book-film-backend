package com.fabio.book_film.domain.film;

import com.fabio.book_film.domain.midia.Midia;
import com.fabio.book_film.domain.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Table(name = "film")
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Film extends Midia {
    private String duration;
    private String month;
    @ManyToOne
    @JoinColumn(name = "user")
    private User user;

    public String getDuration() {
        return duration;
    }
    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getMonth() {
        return month;
    }
    public void setMonth(String month) {
        this.month = month;
    }
}
