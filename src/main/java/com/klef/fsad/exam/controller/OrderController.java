package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping
    public Order addOrder(@RequestBody Order order) {
        return service.addOrder(order);
    }

    @GetMapping
    public List<Order> getOrders() {
        return service.getAllOrders();
    }

    // ✅ DELETE METHOD ADDED
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable int id) {
        service.deleteOrder(id);
        return "Order Deleted Successfully";
    }
}