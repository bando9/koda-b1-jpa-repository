package com.koda.kodaticket.ticket.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.koda.kodaticket.ticket.models.Ticket;

public interface TicketRepository {

    // get ticket detail
    Optional<Ticket> findById(long id);

    // get all ticket
    List<Ticket> findAfter(long afterId, int limit);

    // create ticket
    Ticket create(String eventName, BigDecimal price, int availableStock);

    boolean insertIfAbsent(Ticket ticket);

    Optional<Ticket> update(Ticket ticket);

    boolean deleteById(long id);

}
