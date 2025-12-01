package com.example.demo.service.impl;

import com.example.demo.model.Category;
import com.example.demo.model.Item;
import com.example.demo.model.Tag;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ItemRepository;
import com.example.demo.repository.TagRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final CategoryRepository categoryRepository;
    private final ItemRepository itemRepository;
    private final TagRepository tagRepository;

    @PostConstruct
    public void init() {
        if (categoryRepository.count() == 0) {

            // Создаем категории
            Category electronics = new Category();
            electronics.setName("Электроника");
            categoryRepository.save(electronics);

            Category books = new Category();
            books.setName("Книги");
            categoryRepository.save(books);

            // Создаем теги
            Tag sale = new Tag();
            sale.setLabel("Скидка");
            tagRepository.save(sale);

            Tag newTag = new Tag();
            newTag.setLabel("Новинка");
            tagRepository.save(newTag);

            // Создаем товары
            Item phone = new Item();
            phone.setName("Смартфон Samsung");
            phone.setPrice(450000);
            phone.setCategory(electronics);
            phone.setTags(Arrays.asList(sale, newTag));
            itemRepository.save(phone);

            Item book = new Item();
            book.setName("Книга по Java");
            book.setPrice(18000);
            book.setCategory(books);
            book.setTags(Arrays.asList(newTag));
            itemRepository.save(book);

            System.out.println("✅ Тестовые данные успешно добавлены!");
        } else {
            System.out.println("ℹ️ Тестовые данные уже есть в базе.");
        }
    }
}
