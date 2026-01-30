package org.example.springjpademo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.springjpademo.model.converters.RatingConverter;
import org.example.springjpademo.model.converters.SpecialFeatureSetConverter;
import org.example.springjpademo.model.converters.YearConverter;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.Year;
import java.util.Set;

@Entity
@Table(name = "film")
@Getter
@Setter
@NoArgsConstructor
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "film_id")
    private int filmId;

    @Column(length = 128)
    private String title;

    @Lob
    private String description;

    @Column(name = "release_year")
    @Convert(converter = YearConverter.class)
    private Year year;

    @Column(name = "language_id")
    private int languageId;

    @Column(name = "original_language_id")
    private int originalLanguage;

    @Column(name = "rental_duration")
    private int rentalDuration;

    @Column(name = "rental_rate", precision = 4, scale = 2, nullable = false)
    private BigDecimal rentalRate;

    private int length;

    @Column(name = "replacement_cost", precision = 5, scale = 2, nullable = false)
    private BigDecimal replacementCost;

    @Column(name = "rating")
    @Convert(converter = RatingConverter.class)
    private Rating rating;

    @Convert(converter = SpecialFeatureSetConverter.class)
    private Set<SpecialFeature> specialFeature;

    @Column(name = "last_update")
    private Instant lastUpdate;
}
