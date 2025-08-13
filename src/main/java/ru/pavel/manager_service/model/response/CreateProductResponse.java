package ru.pavel.manager_service.model.response;

import java.time.LocalDateTime;
import java.util.Map;

public record CreateProductResponse(String name, String description, Map<String, String> feature, LocalDateTime createdAt) {
}
