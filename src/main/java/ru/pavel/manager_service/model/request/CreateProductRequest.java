package ru.pavel.manager_service.model.request;

import jakarta.validation.constraints.NotBlank;

import java.util.Map;

public record CreateProductRequest(
        @NotBlank(message = "Не может быть пустым")
        String name,
        String description,
        Map<String, String> feature) {
}
