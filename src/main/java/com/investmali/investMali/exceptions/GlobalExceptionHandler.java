package com.investmali.investMali.exceptions;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private Map<String, Object> baseBody(HttpStatus status, String error, String path) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", OffsetDateTime.now().toString());
        body.put("status", status.value());
        body.put("error", error);
        body.put("path", path);
        return body;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        Map<String, Object> body = baseBody(status, "Bad Request", request.getRequestURI());

        List<Map<String, String>> errors = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(this::toFieldError)
            .collect(Collectors.toList());

        body.put("message", "Validation failed");
        body.put("errors", errors);
        return ResponseEntity.status(status).body(body);
    }

    private Map<String, String> toFieldError(FieldError fe) {
        Map<String, String> e = new HashMap<>();
        e.put("field", fe.getField());
        e.put("rejectedValue", fe.getRejectedValue() == null ? "null" : fe.getRejectedValue().toString());
        e.put("message", fe.getDefaultMessage());
        return e;
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> handleConstraintViolation(ConstraintViolationException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        Map<String, Object> body = baseBody(status, "Bad Request", request.getRequestURI());
        List<Map<String, String>> errors = ex.getConstraintViolations()
            .stream()
            .map(this::toConstraintError)
            .collect(Collectors.toList());
        body.put("message", "Constraint violation");
        body.put("errors", errors);
        return ResponseEntity.status(status).body(body);
    }

    private Map<String, String> toConstraintError(ConstraintViolation<?> v) {
        Map<String, String> e = new HashMap<>();
        e.put("property", v.getPropertyPath() == null ? "" : v.getPropertyPath().toString());
        e.put("invalidValue", v.getInvalidValue() == null ? "null" : v.getInvalidValue().toString());
        e.put("message", v.getMessage());
        return e;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleNotReadable(HttpMessageNotReadableException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        Map<String, Object> body = baseBody(status, "Bad Request", request.getRequestURI());
        body.put("message", rootMessage(ex));
        return ResponseEntity.status(status).body(body);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        Map<String, Object> body = baseBody(status, "Bad Request", request.getRequestURI());
        body.put("message", ex.getMessage());
        return ResponseEntity.status(status).body(body);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleDataIntegrity(DataIntegrityViolationException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;
        Map<String, Object> body = baseBody(status, "Conflict", request.getRequestURI());
        body.put("message", rootMessage(ex));
        return ResponseEntity.status(status).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneral(Exception ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        Map<String, Object> body = baseBody(status, "Internal Server Error", request.getRequestURI());
        body.put("message", rootMessage(ex));
        return ResponseEntity.status(status).body(body);
    }

    private String rootMessage(Throwable t) {
        Throwable cur = t;
        while (cur.getCause() != null) cur = cur.getCause();
        return cur.getMessage() == null ? t.toString() : cur.getMessage();
    }
}
