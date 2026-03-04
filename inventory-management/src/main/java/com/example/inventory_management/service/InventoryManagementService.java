package com.example.inventory_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventory_management.model.InventoryManagementEntity;
import com.example.inventory_management.repository.InventoryManagementRepository;

@Service
public class InventoryManagementService {
	
	
	@Autowired
	InventoryManagementRepository inventoryManagementRepository;
	
	
	public List<InventoryManagementEntity> get_all_products() {
		return inventoryManagementRepository.findAll();
	}

	public Optional<InventoryManagementEntity> get_product_by_id(Long id) {
		return inventoryManagementRepository.findById(id);
	}
	
	
	public InventoryManagementEntity add_product(InventoryManagementEntity inventoryManagementEntity) {
		return inventoryManagementRepository.save(inventoryManagementEntity);
	}
	
	public InventoryManagementEntity update_product(InventoryManagementEntity inventoryManagementEntity) {
		return inventoryManagementRepository.save(inventoryManagementEntity);
	}
	
	public void delete_product(Long id) {
		inventoryManagementRepository.deleteById(id);
	}
	
	public List<InventoryManagementEntity> search_by_name(String name) {
		return inventoryManagementRepository.findByName(name);
	}
}
