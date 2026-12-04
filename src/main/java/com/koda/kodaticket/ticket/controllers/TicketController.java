package com.koda.kodaticket.ticket.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodaticket.ticket.dtos.TicketDto;
import com.koda.kodaticket.ticket.services.TicketService;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<TicketDto.Response>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

}
