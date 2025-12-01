package com.example.demo.service.impl;


import com.example.demo.model.Item;
import com.example.demo.repository.ItemRepository;
import com.example.demo.service.ItemService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    public ItemServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public List<Item> getAllItems() { return itemRepository.findAll(); }

    @Override
    public Item getItemById(Long id) { return itemRepository.findById(id).orElse(null); }

    @Override
    public Item createItem(Item item) { return itemRepository.save(item); }

    @Override
    public void deleteItem(Long id) { itemRepository.deleteById(id); }
}

