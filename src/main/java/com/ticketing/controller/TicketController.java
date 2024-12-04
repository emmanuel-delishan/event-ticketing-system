package com.ticketing.controller;

import com.ticketing.model.Ticket;
import com.ticketing.service.TicketPoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class TicketController {
    private final TicketPoolService ticketPoolService;

    @GetMapping
    public ResponseEntity<List<Ticket>> getAvailableTickets() {
        List<Ticket> availableTickets = ticketPoolService.getAvailableTickets();
        return ResponseEntity.ok(availableTickets);
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> getAvailableTicketCount() {
        int count = ticketPoolService.availableTickets();
        return ResponseEntity.ok(count);
    }
}