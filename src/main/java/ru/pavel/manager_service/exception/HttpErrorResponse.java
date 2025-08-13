package ru.pavel.admin_service.exception;

public record HttpErrorResponse(int code, String type, String message) {
}
