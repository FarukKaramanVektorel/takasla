package com.takasla.data.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Converter
public class LongArrayConverter implements AttributeConverter<List<Long>, String> {

    @Override
    public String convertToDatabaseColumn(List<Long> attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return "{}"; // PostgreSQL boş array
        }

        String joined = attribute.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        return "{" + joined + "}";
    }

    @Override
    public List<Long> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.equals("{}")) {
            return List.of();
        }

        return Arrays.stream(
                        dbData.replace("{", "").replace("}", "").split(",")
                )
                .map(Long::valueOf)
                .collect(Collectors.toList());
    }
}

