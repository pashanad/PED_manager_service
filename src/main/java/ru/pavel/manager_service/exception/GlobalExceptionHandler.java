package ru.pavel.manager_service.exception;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.pavel.manager_service.exception.customException.CustomForbiddenException;

import static java.util.stream.Collectors.joining;
import static ru.pavel.manager_service.error_message.ErrorMessages.FORBIDDEN_MESSAGE;
import static ru.pavel.manager_service.error_message.ErrorMessages.PRODUCT_EXISTS;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<HttpErrorResponse> handleEntityNotFoundException(EntityNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new HttpErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        HttpStatus.NOT_FOUND.getReasonPhrase(),
                        e.getMessage()
                ));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<HttpErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(joining("; "));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new HttpErrorResponse(
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        message
                ));
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<HttpErrorResponse> handleAccessDeniedException(AccessDeniedException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new HttpErrorResponse(
                        HttpStatus.FORBIDDEN.value(),
                        HttpStatus.FORBIDDEN.getReasonPhrase(),
                        FORBIDDEN_MESSAGE
                ));
    }

    @ExceptionHandler(CustomForbiddenException.class)
    public ResponseEntity<HttpErrorResponse> handleCustomForbiddenException(CustomForbiddenException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new HttpErrorResponse(
                        HttpStatus.FORBIDDEN.value(),
                        HttpStatus.FORBIDDEN.getReasonPhrase(),
                        e.getMessage()
                ));
    }

    @ExceptionHandler(EntityExistsException.class)
    public ResponseEntity<HttpErrorResponse> handleEntityExistsException(EntityExistsException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new HttpErrorResponse(
                        HttpStatus.CONFLICT.value(),
                        HttpStatus.CONFLICT.getReasonPhrase(),
                        PRODUCT_EXISTS
                ));
    }
}