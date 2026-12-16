package com.DV.crud_DTO.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//@RestControllerAdvice is an annotation in Spring Boot used to handle exceptions globally across all REST controllers.

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> HandelRunTime(RuntimeException r){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(r.getMessage());
    }

    @ExceptionHandler(ResNotFoundException.class)
    public ResponseEntity<String> HandleNotFound(ResNotFoundException not){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(not.getMessage());
    }


    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<String> HandleDuplicate(DuplicateResourceException dup){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(dup.getMessage());
    }

}
