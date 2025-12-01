package com.example.demo.controller;

import com.example.demo.model.Item;
import com.example.demo.service.ItemService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) { this.itemService = itemService; }

    @GetMapping
    public List<Item> getAllItems() { return itemService.getAllItems(); }

    @GetMapping("/{id}")
    public Item getItemById(@PathVariable Long id) { return itemService.getItemById(id); }

    @PostMapping
    public Item createItem(@RequestBody Item item) { return itemService.createItem(item); }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id) { itemService.deleteItem(id); }
}

