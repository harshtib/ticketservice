package com.coforge.ticketservice.exception;

public class TicketAlreadyCancelledException
        extends RuntimeException {

    public TicketAlreadyCancelledException(String message) {
        super(message);
    }
}