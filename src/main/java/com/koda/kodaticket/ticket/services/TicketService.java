package com.koda.kodaticket.ticket.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.koda.kodaticket.ticket.dtos.TicketDto;
import com.koda.kodaticket.ticket.models.Ticket;
import com.koda.kodaticket.ticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository repository;

    public List<TicketDto.Response> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public Optional<Ticket> findById(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("id cannot under zero");
        }
        return repository.findById(id);
    }

    private TicketDto.Response toResponse(Ticket ticket) {
        return new TicketDto.Response(
                ticket.id(),
                ticket.eventName(),
                ticket.price(),
                ticket.availableStock());
    }
}
