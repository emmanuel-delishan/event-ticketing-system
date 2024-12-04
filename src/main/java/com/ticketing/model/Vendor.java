package com.ticketing.model;

import com.ticketing.service.TicketPoolService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Slf4j
@RequiredArgsConstructor
public class Vendor implements Runnable {
    private final TicketPoolService ticketPoolService;
    private final String vendorName;
    private final int releaseRate;

    @Override
    public void run() {
        log.info("{} started releasing tickets", vendorName);
        Random random = new Random();
        while (!Thread.currentThread().isInterrupted()) {
            try {
                List<Ticket> ticketsToRelease = generateTickets(releaseRate);
                ticketPoolService.addTickets(ticketsToRelease);
                log.info("{} released {} tickets", vendorName, ticketsToRelease.size());
                TimeUnit.SECONDS.sleep(random.nextInt(5) + 1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private List<Ticket> generateTickets(int count) {
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(new Ticket("Event-" + System.currentTimeMillis(), 50.0 + Math.random() * 50));
        }
        return tickets;
    }
}