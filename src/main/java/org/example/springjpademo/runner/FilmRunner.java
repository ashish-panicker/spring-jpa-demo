package org.example.springjpademo.runner;

import lombok.extern.slf4j.Slf4j;
import org.example.springjpademo.model.Film;
import org.example.springjpademo.model.Rating;
import org.example.springjpademo.model.SpecialFeature;
import org.example.springjpademo.repository.FilmRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.Year;
import java.util.EnumSet;

@Component
@Slf4j
public class FilmRunner implements CommandLineRunner {

    private final FilmRepository repository;

    public FilmRunner(FilmRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("===========STARTING FILM RUNNER=============");

        log.info("=============DELETING ALL ENTRIES===========");

        Film film = new Film();
        film.setTitle("JPA Film Test");
        film.setDescription("Testing film entries using JPA");
        film.setYear(Year.of(2026));
        film.setLanguageId(10);
        film.setOriginalLanguage(10);
        film.setRentalDuration(120);
        film.setRentalRate(new BigDecimal("3.99"));
        film.setLength(110);
        film.setReplacementCost(new BigDecimal("4.99"));
        film.setRating(Rating.PG_13);
        film.setSpecialFeature(
                EnumSet.of(
                        SpecialFeature.TRAILERS,
                        SpecialFeature.DELETED_SCENES
                )
        );
        film.setLastUpdate(Instant.now());

        log.info("===========Saving Film===============");

        repository.save(film);

        log.info("===========ENDING FILM RUNNER=============");
    }
}
