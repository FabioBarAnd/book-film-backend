package com.fabio.book_film.domain.serie;

import com.fabio.book_film.domain.midia.Midia;
import com.fabio.book_film.domain.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Table(name = "serie")
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Serie extends Midia {
    private String season;
    @Column(name = "inicialMonth")
    private String inicialMonth;
    @Column(name = "endMonth")
    private String endMonth;
    @ManyToOne
    @JoinColumn(name = "user")
    private User user;

    public String getSeason() {
        return season;
    }
    public void setSeason(String season) {
        this.season = season;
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
}
