package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.service.DeliveryService;

@RestController
@RequestMapping("/deliveries")
public class DeliveryController {

    @Autowired
    private DeliveryService service;

    @PostMapping
    public Delivery addDelivery(@RequestBody Delivery delivery) {
        return service.addDelivery(delivery);
    }

    @GetMapping
    public List<Delivery> getDeliveries() {
        return service.getAllDeliveries();
    }

    @GetMapping("/{id}")
    public Delivery getDeliveryById(@PathVariable int id) {
        return service.getDeliveryById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteDelivery(@PathVariable int id) {
        service.deleteDelivery(id);
        return "Delivery Deleted Successfully";
    }
}
