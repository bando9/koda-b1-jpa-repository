package com.koda.kodaticket.ticket.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.koda.kodaticket.ticket.models.Ticket;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
@Primary
public class InMemoryTicketRepository implements TicketRepository {
    private static final Logger log = LoggerFactory.getLogger(InMemoryTicketRepository.class);
    // private final AtomicLong idGenerator = new AtomicLong(6);

    private final ConcurrentNavigableMap<Long, Ticket> tickets = new ConcurrentSkipListMap<>(
            Map.of(
                    1L, new Ticket(1L, "ticket dummy #1", new BigDecimal("30000"), 60),
                    2L, new Ticket(2L, "ticket dummy #2", new BigDecimal("50000"), 60),
                    3L, new Ticket(3L, "ticket dummy #3", new BigDecimal("35000"), 60),
                    4L, new Ticket(4L, "ticket dummy #4", new BigDecimal("40000"), 60),
                    5L, new Ticket(5L, "ticket dummy #5", new BigDecimal("45000"), 60)));

    private final AtomicLong lastId = new AtomicLong(tickets.lastKey());

    @PostConstruct
    void insertSeedData() {
        log.info("Ticket repository initialized with {} tickets", tickets.size());
    }

    @PreDestroy
    public void shutdown() {
        log.info("Ticket repository shutting down");
    }

    @Override
    public List<Ticket> findAfter(long afterId, int limit) {

        if (afterId < 0 || limit < 1 || limit > 101) {
            throw new IllegalArgumentException("invalid pagination parameter");
        }

        return tickets.tailMap(afterId, false)
                .values()
                .stream()
                .limit(limit)
                .toList();
    }

    @Override
    public Optional<Ticket> findById(long id) {
        return Optional.ofNullable(tickets.get(id));
    }

    @Override
    public Ticket create(String eventName, BigDecimal price, int availableStock) {

        Ticket ticket;

        do {
            long id = lastId.incrementAndGet();
            ticket = new Ticket(id, eventName, price, availableStock);
        } while (!insertIfAbsent(ticket));

        return ticket;
    }

    @Override
    public boolean insertIfAbsent(Ticket ticket) {
        Objects.requireNonNull(ticket, "Ticket is required");

        boolean inserted = tickets.putIfAbsent(ticket.id(), ticket) == null;

        if (inserted) {
            lastId.accumulateAndGet(ticket.id(), Math::max);
        }

        return inserted;
    }

    @Override
    public Optional<Ticket> update(Ticket ticket) {
        Objects.requireNonNull(ticket, "Ticket is required");

        Ticket previous = tickets.replace(ticket.id(), ticket);

        return previous == null
                ? Optional.empty()
                : Optional.of(ticket);
    }

    @Override
    public boolean deleteById(long id) {
        return tickets.remove(id) != null;
    };

}
