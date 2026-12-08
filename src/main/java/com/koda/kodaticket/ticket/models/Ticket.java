package com.koda.kodaticket.ticket.models;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.With;

@With
public record Ticket(

                @NotBlank(message = "ticket ID required") long id,
                @NotBlank(message = "name is required") String eventName,
                @NotNull(message = "ticket price required") @DecimalMin(value = "0.0", inclusive = false, message = "price cannot less than zero") BigDecimal price,
                @Min(value = 0, message = "stock minimum 0") int availableStock) {
}
