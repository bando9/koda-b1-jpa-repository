package com.koda.kodaticket.ticket.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.koda.kodaticket.ticket.models.Ticket;
import com.koda.kodaticket.ticket.models.TicketPage;
import com.koda.kodaticket.ticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
    private static final int MAX_PAGE_SIZE = 100;
    private static final BigDecimal MIN_TICKET_PRICE = new BigDecimal("1000");

    private final TicketRepository repository;

    public TicketPage findPage(long afterId, int size) {
        if (afterId < 0) {
            throw new IllegalArgumentException("Cannot be negative");
        }

        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }

        List<Ticket> results = repository.findAfter(afterId, size + 1);

        boolean hasMore = results.size() > size;

        List<Ticket> items = hasMore ? results.subList(0, size) : results;

        Long nextCursor = hasMore ? items.getLast().id() : null;

        return new TicketPage(items, nextCursor);

    }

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

    public Optional<Ticket> update(
            long id, String name, BigDecimal price, int availableStock) {
        validateId(id);
        validatePrice(price);
        Ticket replacement = new Ticket(id, normalizedName(name), price, availableStock);

        return repository.update(replacement);

    }

    public boolean deletedById(long id) {
        validateId(id);

        return repository.deleteById(id);
    }

    // *Helper
    public void validateId(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Ticket ID <= 0");
        }
    }

    public void validatePrice(BigDecimal price) {
        if (price == null || price.compareTo(MIN_TICKET_PRICE) < 0) {
            throw new IllegalArgumentException("Minimum ticket price is IDR 1000.");
        }
    }

    public String normalizedName(String name) {
        return name == null ? null : name.strip();
    }
}
