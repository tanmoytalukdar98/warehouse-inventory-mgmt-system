package com.inventory.inventory_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.inventory_management.entity.Sales;

public interface SalesRepository
        extends JpaRepository<Sales, Long> {
}