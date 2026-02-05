package com.java.ecom.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.ecom.Entity.Item;
import com.java.ecom.Service.ItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/items")
public class ItemController {
	private final ItemService service;

	public ItemController(ItemService service) {
		super();
		this.service = service;
	}
	
	//Add item
	@PostMapping
	public ResponseEntity<Item> addItem(@Valid @RequestBody Item item){
		return  ResponseEntity.ok(service.addItem(item));
	}
	
	//Get item by id
	@GetMapping("/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id) {
		Item item=service.getById(id);
		if(item == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(item);
		
	}
	
	//Get all items
	@GetMapping
	public ResponseEntity<List<Item>> getAllItems() {
	    return ResponseEntity.ok(service.getAllItems());
	}


}
