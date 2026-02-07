package com.hackathon.coffeeshop.service;

import com.hackathon.coffeeshop.model.Order;
import org.springframework.stereotype.Service;

@Service
public class PriorityService {

    /**
     * Priority score:
     * - Gold customer bonus
     * - Shorter prep time → higher priority
     */
    public int calculatePriority(Order order) {

        int score = 0;

        // Gold customer bonus
        if (order.isGold()) {
            score += 20;
        }

        // Shorter drinks get higher priority
        int prepTime = order.getDrink().getPrepTime();
        score += Math.max(0, 10 - prepTime);

        return score;
    }
}
