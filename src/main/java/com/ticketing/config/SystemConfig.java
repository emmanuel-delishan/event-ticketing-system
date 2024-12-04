package com.ticketing.config;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class SystemConfig {
    private int totalTickets = 1000;
    private int vendorReleaseRate = 10;
    private int customerPurchaseRate = 5;
    private boolean systemRunning = false;

    public synchronized void updateConfig(int totalTickets, int vendorRate, int customerRate) {
        this.totalTickets = totalTickets;
        this.vendorReleaseRate = vendorRate;
        this.customerPurchaseRate = customerRate;
    }
}