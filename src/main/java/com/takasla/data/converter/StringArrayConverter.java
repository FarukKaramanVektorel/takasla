package com.takasla.data.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Converter
public class StringArrayConverter implements AttributeConverter<List<String>, String> {

    @Override
    public String convertToDatabaseColumn(List<String> attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return "{}"; // PostgreSQL boş array
        }

        String joined = attribute.stream()
                .map(s -> "\"" + s + "\"")
                .collect(Collectors.joining(","));

        return "{" + joined + "}";
    }

    @Override
    public List<String> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.equals("{}")) {
            return List.of();
        }

        return Arrays.stream(
                        dbData.replace("{", "").replace("}", "").split(",")
                )
                .map(s -> s.replace("\"", ""))
                .collect(Collectors.toList());
    }
}

