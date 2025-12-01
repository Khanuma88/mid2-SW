package com.example.demo;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CategoryServiceImplTest {

    private CategoryRepository categoryRepository;
    private CategoryServiceImpl categoryService;

    @BeforeEach
    void setUp() {
        categoryRepository = Mockito.mock(CategoryRepository.class);
        categoryService = new CategoryServiceImpl(categoryRepository);
    }

    @Test
    void getAllCategories_returnsList() {
        List<Category> mockList = Arrays.asList(
                new Category(1L, "Cat1"),
                new Category(2L, "Cat2")
        );

        when(categoryRepository.findAll()).thenReturn(mockList);

        List<Category> result = categoryService.getAllCategories();

        assertEquals(2, result.size());
        verify(categoryRepository, times(1)).findAll();
    }

    @Test
    void getCategoryById_returnsCategory() {
        Category category = new Category(1L, "TestCat");
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));

        Category result = categoryService.getCategoryById(1L);

        assertNotNull(result);
        assertEquals("TestCat", result.getName());
        verify(categoryRepository).findById(1L);
    }

    @Test
    void createCategory_savesCategory() {
        Category category = new Category(1L, "NewCat");
        when(categoryRepository.save(category)).thenReturn(category);

        Category result = categoryService.createCategory(category);

        assertEquals("NewCat", result.getName());
        verify(categoryRepository).save(category);
    }

    @Test
    void deleteCategory_callsRepository() {
        categoryService.deleteCategory(5L);

        verify(categoryRepository).deleteById(5L);
    }
}
