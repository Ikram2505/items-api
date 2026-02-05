package com.java.ecom.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.java.ecom.Entity.Item;

@Service
public class ItemService {
	//Thread safe list and ID counter
	private final List<Item> items=new ArrayList<Item>();
	private  Long idcounter=1L;
	
	//add item
	public Item addItem(Item item) {
		item.setId(idcounter++);
		items.add(item);
		return item;
	}
	
	//get item by id
	public Item getById(Long id) {
		for(Item item:items) {
			if(item.getId().equals(id)) {
				return item;
			}
		}
		return null;
	}
	
	//Get all items
	public List<Item> getAllItems() {
	    return items;
	}


}
