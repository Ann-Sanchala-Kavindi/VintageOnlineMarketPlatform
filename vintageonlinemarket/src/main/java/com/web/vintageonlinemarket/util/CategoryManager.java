package com.web.vintageonlinemarket.util;



/**
 * Singleton class to manage category operations.
 * Ensures only one instance of CategoryManager exists.
 */
public class CategoryManager {

    // Step 1: Create a single static instance (only one object)
    private static CategoryManager instance;

    // Step 2: Private constructor - no other class can create this object
    private CategoryManager() {
        System.out.println("CategoryManager instance created");
    }

    // Step 3: Public method to return the single instance
    public static CategoryManager getInstance() {
        if (instance == null) {
            instance = new CategoryManager(); // created only once
        }
        return instance;
    }

    // Step 4: Example method
    public void showCategoryMessage() {
        System.out.println("Singleton Pattern: Only one CategoryManager instance is used.");
    }
}

