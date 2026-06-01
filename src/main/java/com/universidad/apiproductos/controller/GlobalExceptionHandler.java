package com.universidad.apiproductos.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/**
 * Manejador global de excepciones para toda la API.
 *
 * Sin esta clase, cuando ocurre un RuntimeException Spring Boot devuelve
 * una página HTML de error (Whitelabel Error Page), lo cual no es apropiado
 * para una API REST. Con @RestControllerAdvice se intercepta la excepción
 * y se devuelve un JSON estructurado con el mensaje de error.
 *
 * Ejemplo de respuesta:
 * GET /api/productos/999 → 404 Not Found
 * { "error": "Producto no encontrado: 999" }
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }
}
