package com.inventory.inventory_management.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.inventory_management.repository.InventoryRepository;
import com.inventory.inventory_management.repository.ProductRepository;
import com.inventory.inventory_management.repository.PurchaseRepository;
import com.inventory.inventory_management.repository.SalesRepository;
import com.inventory.inventory_management.repository.SupplierRepository;
import com.inventory.inventory_management.repository.WarehouseRepository;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private SalesRepository salesRepository;

    @GetMapping("/stats")
    public Map<String, Long> getStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("products", productRepository.count());
        stats.put("suppliers", supplierRepository.count());
        stats.put("warehouses", warehouseRepository.count());
        stats.put("inventory", inventoryRepository.count());
        stats.put("purchases", purchaseRepository.count());
        stats.put("sales", salesRepository.count());

        return stats;
    }
}