package com.ecommerce.inventory.exception;

import com.ecommerce.inventory.model.Inventory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ValidationException {

    @ExceptionHandler(HandleInventoryNotFound.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(HandleInventoryNotFound e){

        Map<String, Object> response = Map.of(
                "message", e.getMessage(),
                "status", HttpStatus.NOT_FOUND.value()
        );
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException e){

        Map<String, String> errors = new HashMap<>();
        for (var err: e.getBindingResult().getFieldErrors()){
            errors.put(err.getField(), err.getDefaultMessage());
        }

        Map<String, Object> response = Map.of(
                "message", "validation error",
                "status", HttpStatus.BAD_REQUEST.value(),
                "errors", errors
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    public ResponseEntity<Map<String, Object>> handleGeneralExceptions(Exception e){
        Map<String, Object> response = Map.of(
                "message", e.getMessage(),
                "status", HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
