package com.koda.kodaticket.ticket.repositories;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.koda.kodaticket.ticket.models.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByIdGreaterThanOrderByIdAsc(Long id, Pageable pageable);

    // // get ticket detail
    // Optional<Ticket> findById(long id);

    // // get all ticket
    // List<Ticket> findAfter(long afterId, int limit);

    // // create ticket
    // Ticket create(String eventName, BigDecimal price, int availableStock);

    // boolean insertIfAbsent(Ticket ticket);

    // Optional<Ticket> update(Ticket ticket);

    // boolean deleteById(long id);

}
