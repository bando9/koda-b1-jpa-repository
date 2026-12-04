package com.koda.kodaticket.ticket.dtos;

import java.math.BigDecimal;

import com.koda.kodaticket.ticket.models.Ticket;

public class TicketDto {

    public record Response(
            long id,
            String eventName,
            BigDecimal price,
            int availableStock) {
        public static Response from(Ticket ticket) {
            return new Response(
                    ticket.id(),
                    ticket.eventName(),
                    ticket.price(),
                    ticket.availableStock());
        }
    };

    public record Request(
            long id,
            String eventName,
            BigDecimal price,
            int availableStock) {
    };

}
