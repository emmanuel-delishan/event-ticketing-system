package com.ticketing.model;

import lombok.Data;
import java.util.UUID;

@Data
public class Ticket {
    private String id;
    private String eventName;
    private double price;
    private boolean sold;

    public Ticket(String eventName, double price) {
        this.id = UUID.randomUUID().toString();
        this.eventName = eventName;
        this.price = price;
        this.sold = false;
    }
}