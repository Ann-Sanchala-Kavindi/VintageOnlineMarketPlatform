package com.web.vintageonlinemarket.observer;



import java.util.ArrayList;
import java.util.List;

public class Seller implements Subject {
    private List<Observer> customers = new ArrayList<>();

    @Override
    public void registerObserver(Observer observer) {
        customers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        customers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer customer : customers) {
            customer.update(message);
        }
    }

    // simulate adding a product
    public void addProduct(String productName) {
        System.out.println("Seller added a new product: " + productName);
        notifyObservers("New product added: " + productName);
    }
}

