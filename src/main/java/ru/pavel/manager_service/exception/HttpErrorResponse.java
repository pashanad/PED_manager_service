package ru.pavel.manager_service.exception;

public record HttpErrorResponse(int code, String type, String message) {
}
