package com.fabio.book_film.controller;

import com.fabio.book_film.domain.film.Film;
import com.fabio.book_film.domain.midia.StatusType;
import com.fabio.book_film.domain.serie.Serie;
import com.fabio.book_film.domain.serie.SerieRequestDTO;
import com.fabio.book_film.domain.serie.SerieResponseDTO;
import com.fabio.book_film.domain.user.User;
import com.fabio.book_film.repositories.SerieRepository;
import com.fabio.book_film.service.SerieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("series")
public class SerieController {
    @Autowired
    private SerieService serieService;

    @Autowired
    private SerieRepository serieRepository;

    @GetMapping
    public List<Serie> listSeries(@AuthenticationPrincipal User user) {
        return serieRepository.findByUser(user);
    }

    // ACEITA JSON
    @PostMapping
    public ResponseEntity<Serie> createSerie(@RequestBody SerieRequestDTO serieRequestDTO, @AuthenticationPrincipal User user) {
        Serie serie = serieService.createSerie(serieRequestDTO, user);
        return ResponseEntity.ok(serie);
    }

//    NÃO ACEITA JSON
//    @PostMapping
//    public ResponseEntity<Serie> create (@RequestParam("name") String name,
//                                         @RequestParam("genre") String genre,
//                                         @RequestParam("statusType") StatusType statusType,
//                                         @RequestParam("score") int score,
//                                         @RequestParam("description") String description,
//                                         @RequestParam("season") String season,
//                                         @RequestParam("inicialMonth") Long inicialMonth,
//                                         @RequestParam("endMonth") Long endMonth
//                                         ) {
//        SerieRequestDTO serieRequestDTO = new SerieRequestDTO(name, genre, statusType, score, description, season, inicialMonth, endMonth);
//        Serie newSerie = this.serieService.createSerie(serieRequestDTO);
//        return ResponseEntity.ok(newSerie);
//    }

//    PRECISA VERIFICAR
//    @CrossOrigin(origins = "*", allowedHeaders = "*")
//    @GetMapping
//    public List<SerieResponseDTO> getAllSeries(@RequestParam(value = "ordenarPor", required = false) String ordenarPor,
//                                               @RequestParam(value = "direcao", required = false) String direcao) {
//        List<SerieResponseDTO> serieList = serieRepository.findAll().stream().map(SerieResponseDTO::new).toList();
//
//        if (ordenarPor != null && direcao != null) {
//            if (ordenarPor.equalsIgnoreCase("name")) {
//                if (direcao.equalsIgnoreCase("asc")) {
//                    Collections.sort(serieList, Comparator.comparing(SerieResponseDTO::getName));
//                } else if (direcao.equalsIgnoreCase("desc")) {
//                    Collections.sort(serieList, Comparator.comparing(SerieResponseDTO::getName).reversed());
//                }
//            } else if (ordenarPor.equalsIgnoreCase("preco")) {
//                if (direcao.equalsIgnoreCase("asc")) {
//                    Collections.sort(serieList, Comparator.comparing(SerieResponseDTO::getPreco));
//                } else if (direcao.equalsIgnoreCase("desc")) {
//                    Collections.sort(serieList, Comparator.comparing(SerieResponseDTO::getPreco).reversed());
//                }
//            }
//        }
//        return serieList;
//    }

//    EXEMPLO DO GETBYID
//    @GetMapping("/{id}")
//    public ResponseEntity<SerieResponseDTO> getSeriesById(@PathVariable UUID id) {
//        SerieResponseDTO responseDTO = serieService.getSeriesDetails(id);
//        return ResponseEntity.ok(responseDTO);
//    }

    @GetMapping("/filter")
    public ResponseEntity<List<SerieResponseDTO>> getFilteredSeries(@RequestParam(defaultValue = "0") int page,
                                                                    @RequestParam(defaultValue = "10") int size,
                                                                    @RequestParam(required = false) String name,
                                                                    @RequestParam(required = false) String genre,
                                                                    @AuthenticationPrincipal User user) {
        List<SerieResponseDTO> series = serieService.getFilteredSeries(name, genre, page, size, user);
        return ResponseEntity.ok(series);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Serie> updateFilm(@PathVariable UUID id, @RequestBody Serie newSerie, @AuthenticationPrincipal User user) {
        Optional<Serie> updatedSerie = serieService.updateSerie(id, newSerie, user);

        if (updatedSerie.isPresent()) {
            return ResponseEntity.ok(updatedSerie.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSerie (@PathVariable UUID id, @AuthenticationPrincipal User user) {
        serieService.deleteSerie(id, user);
        return ResponseEntity.noContent().build();
    }
}
