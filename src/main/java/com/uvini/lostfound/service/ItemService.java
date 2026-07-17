package com.uvini.lostfound.service;

import com.uvini.lostfound.model.Item;
import com.uvini.lostfound.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    // Get all items
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // Get item by ID
    public Item getItemById(Long id) {
        return itemRepository.findById(id).orElse(null);
    }

    // Save item
    public Item saveItem(Item item) {
        return itemRepository.save(item);
    }

    // Delete item
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}