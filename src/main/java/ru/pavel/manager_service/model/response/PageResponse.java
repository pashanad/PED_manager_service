package ru.pavel.manager_service.model.response;

import java.util.List;

public record PageResponse<T>(List<T> content, int page, int size, long totalElements) {

}
