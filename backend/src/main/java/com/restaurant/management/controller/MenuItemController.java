package com.restaurant.management.controller;

import org.springframework.http.HttpStatus;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import com.restaurant.management.service.*;

import jakarta.validation.Valid;

import com.restaurant.management.entity.*;


@RestController
public class MenuItemController {
	
	private final MenuItemService menuItemService;
	
	public MenuItemController(MenuItemService menuItemService) {
		this.menuItemService = menuItemService;
	}
	
	@PostMapping("/api/menu-items")
	public MenuItem createMenu(@Valid @RequestBody MenuItem m) {
		return menuItemService.create(m);
	}
	
	@GetMapping("/api/menu-items")
	public List<MenuItem> getAll(){
		return menuItemService.getAll();
	}
	
	@GetMapping("/api/menu-items/{id}")
	public MenuItem findByID(@PathVariable long id){
		
		return menuItemService.findByID(id);
	}
	
	@PutMapping("/api/menu-items/{id}")
	public MenuItem updateMenuItem(@Valid @RequestBody MenuItem m,@PathVariable long id) {
		return menuItemService.updateMenu(m, id);
		
	}
	
	@DeleteMapping("/api/menu-items/{id}")
	public ResponseEntity<String> deleteMenuItem(@PathVariable long id) {
		
	     
		menuItemService.deleteMenuItemById(id);
		

		 return ResponseEntity.status(HttpStatus.OK).body("Menu Item Deleted Successfully");

}
	}
