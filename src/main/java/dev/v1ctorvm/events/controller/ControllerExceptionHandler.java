package dev.v1ctorvm.events.controller;

import dev.v1ctorvm.events.DTO.ErrorDTO;
import dev.v1ctorvm.events.exception.NotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(exception = NotFoundException.class)
    public ResponseEntity<ErrorDTO> handleNotFoundException(NotFoundException exception){
        return ResponseEntity.status(404).body(new ErrorDTO(exception.getMessage()));
    }
}
