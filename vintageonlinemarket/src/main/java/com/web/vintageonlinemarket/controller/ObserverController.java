package com.web.vintageonlinemarket.controller;



import com.web.vintageonlinemarket.observer.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/observer")
public class ObserverController {

    @GetMapping("/test")
    public String testObserverPattern() {
        Seller seller = new Seller();

        // Create some customers (observers)
        Customer c1 = new Customer("Alice");
        Customer c2 = new Customer("Bob");
        Customer c3 = new Customer("Charlie");

        // Register customers
        seller.registerObserver(c1);
        seller.registerObserver(c2);
        seller.registerObserver(c3);

        // Seller adds new product
        seller.addProduct("Vintage Lamp");

        return "Observer Pattern executed — check console for notifications!";
    }
}

