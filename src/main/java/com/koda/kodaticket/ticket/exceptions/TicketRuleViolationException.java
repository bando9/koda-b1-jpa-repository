package com.koda.kodaticket.ticket.exceptions;

public class TicketRuleViolationException extends RuntimeException {
    public TicketRuleViolationException(String message) {
        super(message);
    }
}
