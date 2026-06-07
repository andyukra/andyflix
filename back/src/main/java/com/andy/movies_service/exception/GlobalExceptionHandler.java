package com.andy.movies_service.exception;

import com.andy.movies_service.dto.ErrorDto;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorDto> methodUnsuported(HttpRequestMethodNotSupportedException ex, WebRequest request) {
        ErrorDto error = new ErrorDto(
                LocalDateTime.now(),
                400,
                ex.getMessage(),
                request.getDescription(false)
        );
        return ResponseEntity.status(400).body(error);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorDto> dataIntegrityViolation(DataIntegrityViolationException ex, WebRequest request) {

        String specificError = ex.getMostSpecificCause().getMessage();

        if(specificError.contains("unique constraint")) specificError = "Ya existe en la base de datos";

        ErrorDto error = new ErrorDto(
                LocalDateTime.now(),
                409,
                specificError,
                request.getDescription(false)
        );
        return ResponseEntity.status(409).body(error);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorDto> badFieldsJson(HttpMessageNotReadableException ex, WebRequest request) {
        ErrorDto error = new ErrorDto(
                LocalDateTime.now(),
                400,
                ex.getMessage(),
                request.getDescription(false)
        );
        return ResponseEntity.status(400).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String ,String>> argumentNoValidJson(MethodArgumentNotValidException ex, WebRequest request) {
        var errors = new HashMap<String, String>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        return ResponseEntity.status(400).body(errors);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDto> argumentNoValidJson(ResourceNotFoundException ex, WebRequest request) {
        ErrorDto error = new ErrorDto(
                LocalDateTime.now(),
                404,
                ex.getMessage(),
                request.getDescription(false)
        );
        return ResponseEntity.status(404).body(error);
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorDto> argumentNoValidJson(UsernameNotFoundException ex, WebRequest request) {
        ErrorDto error = new ErrorDto(
                LocalDateTime.now(),
                404,
                ex.getMessage(),
                request.getDescription(false)
        );
        return ResponseEntity.status(404).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleException(Exception ex, WebRequest request) {
        ErrorDto error = new ErrorDto(
                LocalDateTime.now(),
                500,
                "Ha ocurrido un error en el servidor",
                request.getDescription(false)
        );
        return ResponseEntity.status(500).body(error);
    }
}
