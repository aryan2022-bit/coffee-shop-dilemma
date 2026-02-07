package com.hackathon.coffeeshop.controller;

import com.hackathon.coffeeshop.model.DrinkType;
import com.hackathon.coffeeshop.model.Order;
import com.hackathon.coffeeshop.scheduler.QueueScheduler;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController {

    private final QueueScheduler scheduler;

    public OrderController(QueueScheduler scheduler) {
        this.scheduler = scheduler;
    }

    // PLACE ORDER
    @PostMapping("/order")
    public Order placeOrder(
            @RequestParam("drink") DrinkType drink,
            @RequestParam(defaultValue = "false") boolean gold
    ) {
        Order order = new Order(drink, gold);
        scheduler.addOrder(order);
        return order;
    }

    // QUEUE
    @GetMapping("/queue")
    public List<Order> getQueue() {
        return scheduler.getQueue();
    }

    // BARISTAS
    @GetMapping("/baristas")
    public List<?> getBaristas() {
        return scheduler.getBaristas();
    }

    // COMPLETED
    @GetMapping("/completed")
    public List<Order> getCompleted() {
        return scheduler.getCompleted();
    }
}
