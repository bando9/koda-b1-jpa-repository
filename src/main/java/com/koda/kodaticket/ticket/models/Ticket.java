package com.koda.kodaticket.ticket.models;

import java.math.BigDecimal;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record Ticket(

        @NotBlank(message = "ticket ID required") long id,
        String eventName,
        @Min(1) BigDecimal price,
        int availableStock) {
}
