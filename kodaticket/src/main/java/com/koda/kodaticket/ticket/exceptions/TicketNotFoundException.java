package com.koda.kodaticket.ticket.exceptions;

public class TicketNotFoundException extends RuntimeException {
    public TicketNotFoundException(long id) {
        super("Ticket with ID" + id + "was not found");
    }
}
