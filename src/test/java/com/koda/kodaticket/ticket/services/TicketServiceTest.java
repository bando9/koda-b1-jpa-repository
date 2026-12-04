package com.koda.kodaticket.ticket.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.koda.kodaticket.ticket.dtos.TicketDto;
import com.koda.kodaticket.ticket.models.Ticket;
import com.koda.kodaticket.ticket.repositories.TicketRepository;

class TicketServiceTest {

        @Test
        void shouldReturnAllTicketsAsResponses() {

                TicketRepository repository = mock(TicketRepository.class);

                List<Ticket> tickets = List.of(
                                new Ticket(1L, "Konser Musik", new BigDecimal("150000"), 50),
                                new Ticket(2L, "Seminar Tech", new BigDecimal("50000"), 100));

                when(repository.findAll()).thenReturn(tickets);

                TicketService service = new TicketService(repository);

                List<TicketDto.Response> results = service.findAll();

                assertEquals(2, results.size());
                assertEquals(1L, results.get(0).id());
                assertEquals("Konser Musik", results.get(0).eventName());
                assertEquals(new BigDecimal("150000"), results.get(0).price());
                assertEquals(50, results.get(0).availableStock());

                verify(repository).findAll();
        }

        @Test
        void shouldReturnTicketWhenIdExists() {
                TicketRepository repository = mock(TicketRepository.class);

                Ticket ticket = new Ticket(
                                1L,
                                "Konser Musik",
                                new BigDecimal("150000"),
                                50);

                when(repository.findById(1L))
                                .thenReturn(Optional.of(ticket));

                TicketService service = new TicketService(repository);

                Optional<Ticket> result = service.findById(1L);

                assertTrue(result.isPresent());
                assertEquals(ticket, result.orElseThrow());
                verify(repository).findById(1L);
        }

        @Test
        void shouldReturnEmptyWhenTicketDoesNotExist() {

                TicketRepository repository = mock(TicketRepository.class);

                when(repository.findById(999L))
                                .thenReturn(Optional.empty());

                TicketService service = new TicketService(repository);

                assertTrue(service.findById(999L).isEmpty());
                verify(repository).findById(999L);
        }

        @Test
        void shouldRejectInvalidTicketId() {

                TicketRepository repository = mock(TicketRepository.class);
                TicketService service = new TicketService(repository);

                assertThrows(
                                IllegalArgumentException.class,
                                () -> service.findById(0L));

                assertThrows(
                                IllegalArgumentException.class,
                                () -> service.findById(-1L));

                verifyNoInteractions(repository);
        }

        @Test
        void shouldCreateTicketWhenEventNameIsAvailable() {

                TicketRepository repository = mock(TicketRepository.class);

                TicketDto.Request request = new TicketDto.Request(
                                "Festival Kuliner",
                                new BigDecimal("75000"),
                                200);

                Ticket savedTicket = new Ticket(
                                1L,
                                "Festival Kuliner",
                                new BigDecimal("75000"),
                                200);

                when(repository.insertIfAbsent(any(Ticket.class))).thenReturn(false);
                when(repository.save(any(Ticket.class))).thenReturn(savedTicket);

                TicketService service = new TicketService(repository);

                TicketDto.Response response = service.create(request);

                assertEquals(1L, response.id());
                assertEquals("Festival Kuliner", response.eventName());
                assertEquals(new BigDecimal("75000"), response.price());
                assertEquals(200, response.availableStock());

                verify(repository).insertIfAbsent(any(Ticket.class));
                verify(repository).save(any(Ticket.class));
        }

        @Test
        void shouldThrowExceptionWhenCreatingDuplicateEventName() {

                TicketRepository repository = mock(TicketRepository.class);

                TicketDto.Request request = new TicketDto.Request(
                                "Festival Kuliner",
                                new BigDecimal("75000"),
                                200);

                when(repository.insertIfAbsent(any(Ticket.class))).thenReturn(true);

                TicketService service = new TicketService(repository);

                IllegalArgumentException exception = assertThrows(
                                IllegalArgumentException.class,
                                () -> service.create(request));

                assertTrue(exception.getMessage().contains("Festival Kuliner"));
                verify(repository).insertIfAbsent(any(Ticket.class));
                verify(repository, never()).save(any(Ticket.class));
        }
}