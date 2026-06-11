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

import com.inventory.inventory_management.entity.Sales;
import com.inventory.inventory_management.repository.SalesRepository;

@RestController
@RequestMapping("/sales")
@CrossOrigin("*")
public class SalesController {

    @Autowired
    private SalesRepository repository;

    @GetMapping
    public List<Sales> getAllSales() {
        return repository.findAll();
    }

    @PostMapping
    public Sales addSale(@RequestBody Sales sale) {
        return repository.save(sale);
    }

    @PutMapping("/{id}")
    public Sales updateSale(
            @PathVariable Long id,
            @RequestBody Sales sale) {

        sale.setSaleId(id);
        return repository.save(sale);
    }

    @DeleteMapping("/{id}")
    public void deleteSale(@PathVariable Long id) {
        repository.deleteById(id);
    }
}