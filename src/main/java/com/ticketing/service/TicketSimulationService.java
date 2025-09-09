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
import java.util.concurrent.Future;

@Service
@RequiredArgsConstructor
public class TicketSimulationService {
    private final TicketPoolService ticketPoolService;
    private final SystemConfig systemConfig;
    private ExecutorService executorService;
    private final List<Future<?>> runningTasks = new ArrayList<>();

    public void startSimulation() {
        if (systemConfig.isSystemRunning()) return;

        systemConfig.setSystemRunning(true);
        ticketPoolService.resetPool();
        executorService = Executors.newCachedThreadPool();

        // Create and start vendors
        for (int i = 0; i < 3; i++) {
            Vendor vendor = new Vendor(ticketPoolService, "Vendor-" + i, systemConfig.getVendorReleaseRate());
            Future<?> task = executorService.submit(vendor);
            runningTasks.add(task);
        }

        // Create and start customers
        for (int i = 0; i < 5; i++) {
            Customer customer = new Customer(ticketPoolService, "Customer-" + i, systemConfig.getCustomerPurchaseRate());
            Future<?> task = executorService.submit(customer);
            runningTasks.add(task);
        }
    }

    public void stopSimulation() {
        if (!systemConfig.isSystemRunning()) return;

        systemConfig.setSystemRunning(false);
        runningTasks.forEach(task -> task.cancel(true));
        runningTasks.clear();

        if (executorService != null) {
            executorService.shutdownNow();
        }
    }
}