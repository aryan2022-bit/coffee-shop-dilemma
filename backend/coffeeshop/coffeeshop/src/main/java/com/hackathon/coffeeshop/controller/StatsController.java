package com.hackathon.coffeeshop.controller;

import com.hackathon.coffeeshop.simulation.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final SimulationEngine engine;

    public StatsController(SimulationEngine engine) {
        this.engine = engine;
    }

    @GetMapping
    public StatsResponse stats() {
        return engine.runSimulation();
    }
}
