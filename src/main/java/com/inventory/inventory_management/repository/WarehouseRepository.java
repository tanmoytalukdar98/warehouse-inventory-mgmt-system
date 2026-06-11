package com.inventory.inventory_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.inventory_management.entity.Warehouse;

public interface WarehouseRepository
        extends JpaRepository<Warehouse, Long> {
}
