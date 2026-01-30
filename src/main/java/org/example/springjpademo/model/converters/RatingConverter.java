package org.example.springjpademo.model.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.example.springjpademo.model.Rating;

@Converter
public class RatingConverter implements AttributeConverter<Rating, String> {

    @Override
    public String convertToDatabaseColumn(Rating attribute) {
        if(attribute == null) return null;

        return switch (attribute) {
            case NC_17 -> "NC-17";
            case PG_13 -> "PG-13";
            default -> attribute.name();
        };
    }

    @Override
    public Rating convertToEntityAttribute(String dbData) {
        if (dbData == null) return  null;
        return switch (dbData) {
            case "NC-17" -> Rating.NC_17;
            case "PG-13" -> Rating.PG_13;
            default -> Rating.valueOf(dbData);
        };
    }
}
