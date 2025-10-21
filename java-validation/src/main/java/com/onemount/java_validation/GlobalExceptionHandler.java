package com.onemount.java_validation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, Object> errors = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String field = error.getField();
            String code = error.getDefaultMessage(); // vd: "400001"
            String message = ErrorUtils.resolveMessage(code);
            errors.put(field, Map.of(
                    "code", code,
                    "field", field,
                    "message", message
            ));
        });

        return ResponseEntity.badRequest().body(Map.of(
                "errorCode", "VALIDATION_ERROR",
                "errors", errors
        ));
    }

}
