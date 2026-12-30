package com.restaurant.management.service;


import org.springframework.stereotype.Service;

import com.restaurant.management.entity.*;
import com.restaurant.management.repository.*;
import java.util.*;
import com.restaurant.management.exception.*;

@Service
public class MenuItemService {
	
	
	private final MenuItemRepository menuItemRepository ;
	
	public MenuItemService(MenuItemRepository menuItemRepository) {
		this.menuItemRepository = menuItemRepository;
	}
	
	public MenuItem create(MenuItem m) {
		return menuItemRepository.save(m);
	}
	
	public List<MenuItem> getAll() {
		return menuItemRepository.findAll();
	}
	
	public MenuItem findByID(long id){
		
		MenuItem menuItemId =menuItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Menu Item Id Not Found"));
		
		return menuItemId;
	}
	
	public MenuItem updateMenu(MenuItem m, long id) {
		
		MenuItem existing=menuItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Menu Item Id Not Found"));
		
	
	    existing.setName(m.getName());
	    
		existing.setDescription(m.getDescription());
		
		existing.setPrice(m.getPrice());
		
		existing.setAvailable(m.isAvailable());
			
		return menuItemRepository.save(existing);
	
	}
	
	public Boolean deleteMenuItemById(long id) {
		
		MenuItem menuItemId = menuItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Menu Item Id Not Found"));
		
		menuItemRepository.deleteById(id);
		
		return true;
	
		
	}
	
	

}
