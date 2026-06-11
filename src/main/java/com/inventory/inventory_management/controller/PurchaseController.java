package com.inventory.inventory_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.inventory_management.entity.Purchase;
import com.inventory.inventory_management.repository.PurchaseRepository;

@RestController
@RequestMapping("/purchases")
@CrossOrigin("*")
public class PurchaseController {

    @Autowired
    private PurchaseRepository repository;

    @GetMapping
    public List<Purchase> getAllPurchases() {
        return repository.findAll();
    }

    @PostMapping
    public Purchase addPurchase(@RequestBody Purchase purchase) {
        return repository.save(purchase);
    }

    @PutMapping("/{id}")
    public Purchase updatePurchase(
            @PathVariable Long id,
            @RequestBody Purchase purchase) {

        purchase.setPurchaseId(id);
        return repository.save(purchase);
    }

    @DeleteMapping("/{id}")
    public void deletePurchase(@PathVariable Long id) {
        repository.deleteById(id);
    }
}