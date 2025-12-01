package com.example.demo.mapper;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.model.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryMapperTest {

    @Test
    void toDto_shouldMapCategoryToDtoCorrectly() {
        Category category = new Category();
        category.setId(1L);
        category.setName("Электроника");

        CategoryDTO dto = CategoryMapper.toDto(category);

        assertNotNull(dto);
        assertEquals(category.getId(), dto.getId());
        assertEquals(category.getName(), dto.getName());
    }

    @Test
    void toDto_shouldReturnNull_whenCategoryIsNull() {
        CategoryDTO dto = CategoryMapper.toDto(null);
        assertNull(dto);
    }

    @Test
    void toEntity_shouldMapDtoToEntityCorrectly() {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(2L);
        dto.setName("Одежда");

        Category category = CategoryMapper.toEntity(dto);

        assertNotNull(category);
        assertEquals(dto.getId(), category.getId());
        assertEquals(dto.getName(), category.getName());
        assertNull(category.getItems()); // коллекция не маппится
    }

    @Test
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        Category category = CategoryMapper.toEntity(null);
        assertNull(category);
    }
}