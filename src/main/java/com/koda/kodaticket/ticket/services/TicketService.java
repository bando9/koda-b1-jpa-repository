package com.koda.kodaticket.ticket.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.koda.kodaticket.common.aspect.TrackExecutionTime;
import com.koda.kodaticket.ticket.config.TicketProperties;
import com.koda.kodaticket.ticket.exceptions.InvalidTicketRequestException;
import com.koda.kodaticket.ticket.exceptions.TicketRuleViolationException;
import com.koda.kodaticket.ticket.models.Ticket;
import com.koda.kodaticket.ticket.models.TicketPage;
import com.koda.kodaticket.ticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
    // private static final int MAX_PAGE_SIZE = 100;
    // private static final BigDecimal MIN_TICKET_PRICE = new BigDecimal("1000");
    private final TicketProperties properties;
    private final TicketRepository repository;

    public Optional<Ticket> findByIdViaSelfInvocation(long id) {
        return this.findById(id);
    }

    @TrackExecutionTime
    public TicketPage findPage(long afterId, int size) {
        if (afterId < 0) {
            throw new InvalidTicketRequestException("Cannot be negative");
        }

        if (size < 1 || size > properties.maxPageSize()) {
            throw new InvalidTicketRequestException("Page size must be between 1 and 100");
        }

        List<Ticket> results = repository.findAfter(afterId, size + 1);

        boolean hasMore = results.size() > size;

        List<Ticket> items = hasMore ? results.subList(0, size) : results;

        Long nextCursor = hasMore ? items.getLast().id() : null;

        return new TicketPage(items, nextCursor);

    }

    @TrackExecutionTime
    public Optional<Ticket> findById(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("id cannot under zero");
        }
        return repository.findById(id);
    }

    public Ticket create(String eventName, BigDecimal price, int availableStock) {

        validatePrice(price);

        String normalizedName = normalizedName(eventName);

        return repository.create(normalizedName, price, availableStock);
    }

    @TrackExecutionTime
    public Optional<Ticket> update(
            long id, String name, BigDecimal price, int availableStock) {
        validateId(id);
        validatePrice(price);
        Ticket replacement = new Ticket(id, normalizedName(name), price, availableStock);

        return repository.update(replacement);

    }

    @TrackExecutionTime
    public boolean deletedById(long id) {
        validateId(id);

        return repository.deleteById(id);
    }

    // *Helper
    public void validateId(long id) {
        if (id <= 0) {
            throw new InvalidTicketRequestException("Ticket ID <= 0");
        }
    }

    public void validatePrice(BigDecimal price) {
        if (price == null || price.compareTo(properties.minPrice()) < 0) {
            throw new TicketRuleViolationException("Minimum ticket price is IDR 1000.");
        }
    }

    public String normalizedName(String name) {
        return name == null ? null : name.strip();
    }
}
