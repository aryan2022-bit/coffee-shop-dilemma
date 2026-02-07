package com.hackathon.coffeeshop.model;

import java.util.UUID;

public class Order {

    private final String id;
    private final DrinkType drink;
    private final boolean gold;

    private int priorityScore;
    private boolean completed;

    public Order(DrinkType drink, boolean gold) {
        this.id = UUID.randomUUID().toString();
        this.drink = drink;
        this.gold = gold;
        this.completed = false;
        this.priorityScore = 0;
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

    public int getPriorityScore() {
        return priorityScore;
    }

    public boolean isCompleted() {
        return completed;
    }

    /* ================= SETTERS ================= */

    public void setPriorityScore(int priorityScore) {
        this.priorityScore = priorityScore;
    }

    public void markCompleted() {
        this.completed = true;
    }
}
