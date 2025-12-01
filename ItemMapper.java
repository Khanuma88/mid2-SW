package com.example.demo.mapper;


import com.example.demo.dto.ItemDTO;
import com.example.demo.model.Item;
import com.example.demo.model.Category;

public class ItemMapper {

    public static ItemDTO toDto(Item item) {
        ItemDTO dto = new ItemDTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setPrice(item.getPrice());
        if (item.getCategory() != null) {
            dto.setCategoryId(item.getCategory().getId());
        }
        return dto;
    }

    public static Item toEntity(ItemDTO dto, Category category) {
        Item item = new Item();
        item.setId(dto.getId());
        item.setName(dto.getName());
        item.setPrice(dto.getPrice());
        item.setCategory(category);
        return item;
    }
}

