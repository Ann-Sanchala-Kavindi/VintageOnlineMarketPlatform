package com.web.vintageonlinemarket.controller;



import com.web.vintageonlinemarket.entity.Category;
import com.web.vintageonlinemarket.service.CategoryService;
import com.web.vintageonlinemarket.util.CategoryManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryService service;

    @GetMapping
    public List<Category> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Category getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Category create(@RequestBody Category category) {
        return service.save(category);
    }

    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @RequestBody Category category) {
        category.setCatId(id);
        return service.save(category);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }


    @GetMapping("/singleton")
    public String testCategorySingleton() {
        // Access Singleton instance
        CategoryManager manager1 = CategoryManager.getInstance();
        CategoryManager manager2 = CategoryManager.getInstance();

        // Use a method from CategoryManager
        manager1.showCategoryMessage();

        // Verify both instances are same
        boolean isSame = (manager1 == manager2);

        return "Singleton working: " + isSame;
    }
}
