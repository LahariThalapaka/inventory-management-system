package com.example.inventory_management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventory_management.model.InventoryManagementEntity;
import com.example.inventory_management.repository.InventoryManagementRepository;
import com.example.inventory_management.service.InventoryManagementService;

@RestController
public class InventoryManagementController {
	
	@Autowired
	InventoryManagementService inventoryManagementService;

	@GetMapping("get-all")
	public List<InventoryManagementEntity> get_all_products() {
		return inventoryManagementService.get_all_products();
	}
	
	@GetMapping("get-all/{id}")
	public Optional<InventoryManagementEntity> get_product_by_id(@PathVariable Long id) {
		return inventoryManagementService.get_product_by_id(id);
	}
	
	@PostMapping("add-product")
	public InventoryManagementEntity add_product(@RequestBody InventoryManagementEntity inventoryManagementEntity) {
		return inventoryManagementService.add_product(inventoryManagementEntity);
	}
	
	@PutMapping("update-product/{id}")
	public void update_product(@PathVariable int id,@RequestBody InventoryManagementEntity inventoryManagementEntity) {
		inventoryManagementEntity.setId(id);
		inventoryManagementService.update_product(inventoryManagementEntity);
	}
	
	@DeleteMapping("delete-product/{id}")
	public void delete_product(@PathVariable Long id) {
		inventoryManagementService.delete_product(id);
	}
	
	@GetMapping("search-product/{name}")
	public List<InventoryManagementEntity> search_by_product(@PathVariable String name) {
		return inventoryManagementService.search_by_name(name);
	}
}
