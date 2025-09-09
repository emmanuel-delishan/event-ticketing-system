package com.ticketing.config;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class SystemConfig {
    private volatile int totalTickets = 1000;
    private volatile int vendorReleaseRate = 10;
    private volatile int customerPurchaseRate = 5;
    private volatile boolean systemRunning = false;

    public synchronized void updateConfig(int totalTickets, int vendorRate, int customerRate) {
        this.totalTickets = totalTickets;
        this.vendorReleaseRate = vendorRate;
        this.customerPurchaseRate = customerRate;
    }
}