package com.ticketing.controller;

import com.ticketing.config.SystemConfig;
import com.ticketing.model.Ticket;
import com.ticketing.service.TicketPoolService;
import com.ticketing.service.TicketSimulationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/system")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class SystemController {
    private final TicketSimulationService simulationService;
    private final SystemConfig systemConfig;
    private final TicketPoolService ticketPoolService;

    @PostMapping("/configure")
    public ResponseEntity<String> configureSystem(@RequestBody Map<String, Integer> config) {
        systemConfig.updateConfig(
                config.get("totalTickets"),
                config.get("vendorReleaseRate"),
                config.get("customerPurchaseRate")
        );
        return ResponseEntity.ok("System configured successfully");
    }

    @PostMapping("/start")
    public ResponseEntity<String> startSimulation() {
        simulationService.startSimulation();
        return ResponseEntity.ok("Simulation started");
    }

    @PostMapping("/stop")
    public ResponseEntity<String> stopSimulation() {
        simulationService.stopSimulation();
        return ResponseEntity.ok("Simulation stopped");
    }

    @GetMapping("/tickets")
    public ResponseEntity<List<Ticket>> getAvailableTickets() {
        return ResponseEntity.ok(ticketPoolService.getAvailableTickets());
    }


}