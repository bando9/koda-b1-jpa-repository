package com.koda.kodaticket.ticket.repositories;

import java.util.List;
import java.util.Optional;

import com.koda.kodaticket.ticket.models.Ticket;

public interface TicketRepository {
    List<Ticket> findAll();

    Optional<Ticket> findById(long id);

    public Ticket save(Ticket ticket);

    boolean insertIfAbsent(Ticket ticket);

}
