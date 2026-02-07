package com.hackathon.coffeeshop.model;

public class Barista {

    private final String name;
    private boolean busy;
    private Order currentOrder;

    public Barista(String name) {
        this.name = name;
        this.busy = false;
    }

    /* ================= GETTERS ================= */

    public String getName() {
        return name;
    }

    public boolean isBusy() {
        return busy;
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }

    /* ================= ACTIONS ================= */

    public void assign(Order order) {
        this.currentOrder = order;
        this.busy = true;
    }

    public void free() {
        this.currentOrder = null;
        this.busy = false;
    }
}
