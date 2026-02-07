package com.hackathon.coffeeshop.simulation;

import com.hackathon.coffeeshop.model.DrinkType;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SimulationEngine {

    private final Random rand = new Random();

    public StatsResponse runSimulation() {
        List<TestCaseResult> results = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            results.add(runTest(i));
        }
        return new StatsResponse(results);
    }

    private TestCaseResult runTest(int id) {
        int customers = 200 + rand.nextInt(101);

        int[] baristaFreeAt = new int[3];
        int[] baristaLoad = new int[3];

        int currentTime = 0;
        int totalWait = 0;
        int complaints = 0;

        for (int i = 0; i < customers; i++) {
            DrinkType drink = pickDrink();
            int arrival = currentTime;
            currentTime += poisson();

            int b = earliest(baristaFreeAt);
            int start = Math.max(arrival, baristaFreeAt[b]);
            int wait = start - arrival;

            if (wait > 8) complaints++;
            totalWait += wait;

            baristaFreeAt[b] = start + drink.getPrepTime();
            baristaLoad[b] += drink.getPrepTime();
        }

        double avgWait = totalWait / (double) customers;
        double avgLoad = (baristaLoad[0] + baristaLoad[1] + baristaLoad[2]) / 3.0;

        return new TestCaseResult(
                id,
                round(avgWait),
                round(baristaLoad[0] / avgLoad),
                round(baristaLoad[1] / avgLoad),
                round(baristaLoad[2] / avgLoad),
                complaints
        );
    }

    private int earliest(int[] t) {
        int idx = 0;
        for (int i = 1; i < 3; i++)
            if (t[i] < t[idx]) idx = i;
        return idx;
    }

    private DrinkType pickDrink() {
        int r = rand.nextInt(100);
        if (r < 25) return DrinkType.COLD_BREW;
        if (r < 45) return DrinkType.ESPRESSO;
        if (r < 60) return DrinkType.AMERICANO;
        if (r < 80) return DrinkType.CAPPUCCINO;
        if (r < 92) return DrinkType.LATTE;
        return DrinkType.SPECIALTY;
    }

    private int poisson() {
        return Math.max(1, (int) (-Math.log(1 - rand.nextDouble()) / 1.4));
    }

    private double round(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
