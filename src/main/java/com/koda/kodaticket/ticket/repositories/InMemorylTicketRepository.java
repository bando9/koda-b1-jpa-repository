package com.koda.kodaticket.ticket.repositories;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.koda.kodaticket.ticket.models.Ticket;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
public class InMemorylTicketRepository implements TicketRepository {
    private static final Logger log = LoggerFactory.getLogger(InMemorylTicketRepository.class);

    private final ConcurrentMap<Long, Ticket> tickets = new ConcurrentHashMap<>(
            Map.of(
                    1L, new Ticket(1L, "ticket dummy #1", new BigDecimal("30000"), 60),
                    2L, new Ticket(2L, "ticket dummy #2", new BigDecimal("30000"), 60),
                    3L, new Ticket(3L, "ticket dummy #3", new BigDecimal("30000"), 60),
                    4L, new Ticket(4L, "ticket dummy #4", new BigDecimal("30000"), 60),
                    5L, new Ticket(5L, "ticket dummy #5", new BigDecimal("30000"), 60)));

    @PostConstruct
    void insertSeedData() {
        log.info("Ticket repository initialized with {} tickets", tickets.size());
    }

    @PreDestroy
    public void shutdown() {
        log.info("Ticket repository shutting down");
    }

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(tickets.values());
    }

    @Override
    public Optional<Ticket> findById(long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public boolean insertIfAbsent(Ticket ticket) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'insertIfAbsent'");
    }

}
