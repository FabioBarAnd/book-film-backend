package com.fabio.book_film.domain.book;

import com.fabio.book_film.domain.midia.Midia;
import com.fabio.book_film.domain.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Table(name = "book")
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Book extends Midia {
    private String author;
    @Column(name = "inicialMonth")
    private String inicialMonth;
    @Column(name = "endMonth")
    private String endMonth;
    private String publisher;
    @ManyToOne
    @JoinColumn(name = "user")
    private User user;

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    public String getInicialMonth() {
        return inicialMonth;
    }
    public void setInicialMonth(String inicialMonth) {
        this.inicialMonth = inicialMonth;
    }

    public String getEndMonth() {
        return endMonth;
    }
    public void setEndMonth(String endMonth) {
        this.endMonth = endMonth;
    }

    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
