package com.inventory.inventory_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.inventory_management.entity.Inventory;

public interface InventoryRepository
        extends JpaRepository<Inventory, Long> {
}