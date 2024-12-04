package com.ticketing.model;

import com.ticketing.service.TicketPoolService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Slf4j
@RequiredArgsConstructor
public class Customer implements Runnable {
    private final TicketPoolService ticketPoolService;
    private final String customerName;
    private final int purchaseRate;

    @Override
    public void run() {
        Random random = new Random();
        while (!Thread.currentThread().isInterrupted()) {
            try {
                purchaseTickets(purchaseRate);
                TimeUnit.SECONDS.sleep(random.nextInt(5) + 1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void purchaseTickets(int count) {
        for (int i = 0; i < count; i++) {
            Ticket ticket = ticketPoolService.removeTicket();
            if (ticket != null) {
                log.info("{} purchased ticket: {}", customerName, ticket.getId());
            } else {
                log.warn("{} could not purchase ticket - no tickets available", customerName);
            }
        }
    }
}