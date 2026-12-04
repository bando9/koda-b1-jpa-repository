package com.koda.kodaticket.ticket.dtos;

import java.math.BigDecimal;

public class TicketDto {

    public record Response(
            long id,
            String eventName,
            BigDecimal price,
            int availableStock) {
    };

    public record Request(
            long id,
            String eventName,
            BigDecimal price,
            int availableStock) {
    };

}
