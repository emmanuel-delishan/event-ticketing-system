package com.ticketing.service;

import com.ticketing.config.SystemConfig;
import com.ticketing.model.Customer;
import com.ticketing.model.Vendor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
@RequiredArgsConstructor
public class TicketSimulationService {
    private final TicketPoolService ticketPoolService;
    private final SystemConfig systemConfig;
    private ExecutorService executorService;
    private final List<Thread> simulationThreads = new ArrayList<>();

    public void startSimulation() {
        if (systemConfig.isSystemRunning()) return;

        systemConfig.setSystemRunning(true);
        executorService = Executors.newCachedThreadPool();

        // Create and start vendors
        for (int i = 0; i < 3; i++) {
            Vendor vendor = new Vendor(ticketPoolService, "Vendor-" + i, systemConfig.getVendorReleaseRate());
            Thread vendorThread = new Thread(vendor);
            vendorThread.start();
            simulationThreads.add(vendorThread);
        }

        // Create and start customers
        for (int i = 0; i < 5; i++) {
            Customer customer = new Customer(ticketPoolService, "Customer-" + i, systemConfig.getCustomerPurchaseRate());
            Thread customerThread = new Thread(customer);
            customerThread.start();
            simulationThreads.add(customerThread);
        }
    }

    public void stopSimulation() {
        if (!systemConfig.isSystemRunning()) return;

        systemConfig.setSystemRunning(false);
        simulationThreads.forEach(Thread::interrupt);
        simulationThreads.clear();

        if (executorService != null) {
            executorService.shutdownNow();
        }
    }
}