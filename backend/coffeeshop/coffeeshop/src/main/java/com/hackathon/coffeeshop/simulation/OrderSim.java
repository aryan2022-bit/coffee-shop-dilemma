package com.hackathon.coffeeshop.simulation;

import com.hackathon.coffeeshop.model.DrinkType;
import com.hackathon.coffeeshop.model.Order;

import java.util.UUID;

public class OrderSim {

    private final String id;
    private final DrinkType drink;
    private final boolean gold;
    private final int prepTime;

    public OrderSim(DrinkType drink, boolean gold) {
        this.id = UUID.randomUUID().toString();
        this.drink = drink;
        this.gold = gold;
        this.prepTime = drink.getPrepTime(); // ✅ CORRECT
    }

    /* ================= GETTERS ================= */

    public String getId() {
        return id;
    }

    public DrinkType getDrink() {
        return drink;
    }

    public boolean isGold() {
        return gold;
    }

    public int getPrepTime() {
        return prepTime;
    }

    /* ================= CONVERSION ================= */

    public Order toOrder() {
        return new Order(drink, gold);
    }
}
