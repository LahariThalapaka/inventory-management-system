package com.example.inventory_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventory_management.model.InventoryManagementEntity;

@Repository
public interface InventoryManagementRepository extends JpaRepository<InventoryManagementEntity, Long> {

	public List<InventoryManagementEntity> findByName(String name);
}
