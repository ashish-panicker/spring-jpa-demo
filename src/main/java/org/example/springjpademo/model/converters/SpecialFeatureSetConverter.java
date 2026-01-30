package org.example.springjpademo.model.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.example.springjpademo.model.SpecialFeature;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;
import java.util.stream.Collectors;

@Converter
public class SpecialFeatureSetConverter implements AttributeConverter<Set<SpecialFeature>, String> {

    @Override
    public String convertToDatabaseColumn(Set<SpecialFeature> attribute) {
        if (attribute == null || attribute.isEmpty()) return null;

        return attribute.stream()
                .map(Enum::name)
                .map(n -> n.replace("_", " "))
                .collect(Collectors.joining(","));
    }

    @Override
    public Set<SpecialFeature> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) return null;
        return Arrays.stream(dbData.split(","))
                .map(String::trim)
                .map(s -> s.replace(" ", "_"))
                .map(SpecialFeature::valueOf)
                .collect(Collectors.toCollection(() -> EnumSet.noneOf(SpecialFeature.class)));
    }
}
