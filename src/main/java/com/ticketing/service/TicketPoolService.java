package com.ticketing.service;

import com.ticketing.model.Ticket;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class TicketPoolService {
    private final ConcurrentLinkedQueue<Ticket> ticketPool = new ConcurrentLinkedQueue<>();
    private final ReentrantLock lock = new ReentrantLock();

    public void addTickets(List<Ticket> tickets) {
        lock.lock();
        try {
            ticketPool.addAll(tickets);
        } finally {
            lock.unlock();
        }
    }

    public Ticket removeTicket() {
        lock.lock();
        try {
            return ticketPool.poll();
        } finally {
            lock.unlock();
        }
    }

    public int availableTickets() {
        return ticketPool.size();
    }

    public List<Ticket> getAvailableTickets() {
        return new ArrayList<>(ticketPool);
    }
}