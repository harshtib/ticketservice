package com.coforge.ticketservice.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            TicketNotFoundException.class)
    public ResponseEntity<?> ticketNotFound(
            TicketNotFoundException ex){

        return ResponseEntity.status(404)
                .body(Map.of(
                        "status",404,
                        "message",ex.getMessage()));
    }

    @ExceptionHandler(
            TicketAlreadyCancelledException.class)
    public ResponseEntity<?> alreadyCancelled(
            TicketAlreadyCancelledException ex){

        return ResponseEntity.badRequest()
                .body(Map.of(
                        "status",400,
                        "message",ex.getMessage()));
    }
}
