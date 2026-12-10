package com.koda.kodaticket.ticket.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.koda.kodaticket.ticket.config.TicketProperties;
import com.koda.kodaticket.ticket.models.Ticket;
import com.koda.kodaticket.ticket.repositories.TicketRepository;

@ExtendWith(MockitoExtension.class)
public class TicketServiceTest {
    @Mock
    private TicketRepository repository;
    private TicketService service;

    @BeforeEach
    void setup() {
        TicketProperties properties = new TicketProperties(new BigDecimal(5000), 20);

        service = new TicketService(properties, repository);
    }

    @Test
    void shouldReturnTicketWhenIdExists() {
        // Arrange
        Ticket ticket = new Ticket(
                1L,
                "Keyboard",
                new BigDecimal("30000"),
                5);

        when(repository.findById(1L))
                .thenReturn(Optional.of(ticket));

        // ACT
        Optional<Ticket> result = service.findById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(ticket, result.orElseThrow());

        verify(repository).findById(1L);
    }

    @Test
    void shouldReturnEmptyWhenTicketDoesNotExists() {
        // Arrange
        when(repository.findById(999L))
                .thenReturn(Optional.empty());
        // Act
        Optional<Ticket> result = service.findById(999L);

        // Assert
        assertTrue(result.isEmpty());
        verify(repository).findById(999L);
    }
}