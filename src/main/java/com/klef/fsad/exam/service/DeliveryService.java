package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository repo;

    public Delivery addDelivery(Delivery delivery) {
        return repo.save(delivery);
    }

    public List<Delivery> getAllDeliveries() {
        return repo.findAll();
    }

    public Delivery getDeliveryById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteDelivery(int id) {
        repo.deleteById(id);
    }
}
