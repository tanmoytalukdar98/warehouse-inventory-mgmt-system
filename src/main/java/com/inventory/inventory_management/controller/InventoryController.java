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

import com.inventory.inventory_management.entity.Inventory;
import com.inventory.inventory_management.repository.InventoryRepository;

@RestController
@RequestMapping("/inventory")
@CrossOrigin("*")
public class InventoryController {

    @Autowired
    private InventoryRepository repository;

    @GetMapping
    public List<Inventory> getAllInventory() {
        return repository.findAll();
    }

    @PostMapping
    public Inventory addInventory(@RequestBody Inventory inventory) {
        return repository.save(inventory);
    }

    @PutMapping("/{id}")
    public Inventory updateInventory(
            @PathVariable Long id,
            @RequestBody Inventory inventory) {

        inventory.setInventoryId(id);
        return repository.save(inventory);
    }

    @DeleteMapping("/{id}")
    public void deleteInventory(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @GetMapping("/low-stock")
    public List<Inventory> lowStock() {
        return repository.findAll()
                .stream()
                .filter(i -> i.getQuantity() < 10)
                .toList();
    }
}