package com.koda.kodaticket.ticket.models;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "tickets")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotBlank(message = "name is required")
    @Size(max = 120)
    @Column(name = "eventName", nullable = false, precision = 14, scale = 2)
    private String eventName;

    @NotNull(message = "ticket price required")
    @DecimalMin(value = "0.0", inclusive = false, message = "price cannot less than zero")
    @Digits(integer = 12, fraction = 2)
    @Column(name = "price", nullable = false, precision = 14, scale = 2)
    private BigDecimal price;

    @PositiveOrZero
    @Max(1_000_000)
    @Column(name = "availableStock", nullable = false)
    private int availableStock;

    public Ticket(String eventName, BigDecimal price, int availableStock) {
        updateDetails(eventName, price, availableStock);
    }

    public void updateDetails(String eventName, BigDecimal price, int avalableStock) {
        this.eventName = eventName;
        this.price = price;
        this.availableStock = avalableStock;
    }
}
