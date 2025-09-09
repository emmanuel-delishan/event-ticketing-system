package com.ticketing.service;

import com.ticketing.config.SystemConfig;
import com.ticketing.model.Ticket;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
public class TicketPoolService {
    private final ConcurrentLinkedQueue<Ticket> ticketPool = new ConcurrentLinkedQueue<>();
    private final AtomicInteger producedTicketCount = new AtomicInteger(0);
    private final SystemConfig systemConfig;

    public void addTickets(List<Ticket> tickets) {
        if (tickets == null || tickets.isEmpty()) return;

        int remainingCapacity = Math.max(0, systemConfig.getTotalTickets() - producedTicketCount.get());
        if (remainingCapacity <= 0) return;

        int toAdd = Math.min(remainingCapacity, tickets.size());
        for (int i = 0; i < toAdd; i++) {
            ticketPool.add(tickets.get(i));
        }
        producedTicketCount.addAndGet(toAdd);
    }

    public Ticket removeTicket() {
        Ticket ticket = ticketPool.poll();
        if (ticket != null) {
            ticket.setSold(true);
        }
        return ticket;
    }

    public int availableTickets() {
        return ticketPool.size();
    }

    public List<Ticket> getAvailableTickets() {
        return new ArrayList<>(ticketPool);
    }

    public void resetPool() {
        ticketPool.clear();
        producedTicketCount.set(0);
    }
}