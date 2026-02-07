package com.hackathon.coffeeshop.scheduler;

import com.hackathon.coffeeshop.model.Barista;
import com.hackathon.coffeeshop.model.Order;
import com.hackathon.coffeeshop.service.PriorityService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.*;

@Component
public class QueueScheduler {

    private final PriorityQueue<Order> waitingQueue =
            new PriorityQueue<>(Comparator.comparingInt(Order::getPriorityScore).reversed());

    private final List<Barista> baristas = new ArrayList<>();
    private final List<Order> completed = new CopyOnWriteArrayList<>();

    private final ScheduledExecutorService executor =
            Executors.newScheduledThreadPool(3);

    private final PriorityService priorityService;

    public QueueScheduler(PriorityService priorityService) {
        this.priorityService = priorityService;
    }

    @PostConstruct
    public void init() {
        baristas.add(new Barista("B1"));
        baristas.add(new Barista("B2"));
        baristas.add(new Barista("B3"));
    }

    /* ================= ADD ORDER ================= */
    public synchronized void addOrder(Order order) {
        int priority = priorityService.calculatePriority(order);
        order.setPriorityScore(priority);
        waitingQueue.add(order);
        assignOrders();
    }

    /* ================= ASSIGN ================= */
    private synchronized void assignOrders() {
        for (Barista b : baristas) {
            if (!b.isBusy() && !waitingQueue.isEmpty()) {
                Order order = waitingQueue.poll();
                startOrder(b, order);
            }
        }
    }

    /* ================= PROCESS ================= */
    private void startOrder(Barista barista, Order order) {
        barista.assign(order);

        long prepSeconds = order.getDrink().getPrepTime() * 60L;

        executor.schedule(() -> {
            barista.free();
            order.markCompleted();
            completed.add(order);
            assignOrders();
        }, prepSeconds, TimeUnit.SECONDS);
    }

    /* ================= GETTERS ================= */
    public List<Order> getQueue() {
        return new ArrayList<>(waitingQueue);
    }

    public List<Barista> getBaristas() {
        return baristas;
    }

    public List<Order> getCompleted() {
        return completed;
    }
}
