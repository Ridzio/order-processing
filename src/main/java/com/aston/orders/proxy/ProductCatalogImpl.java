package com.aston.orders.proxy;

import com.aston.orders.entity.Product;

import java.util.Map;

/**
 * Имитация обращения к БД/внешнему сервису — с задержкой.
 */
public class ProductCatalogImpl implements ProductCatalog {

    private final Map<String, Product> database = Map.of(
            "P1", new Product("P1", "Клавиатура", 2500),
            "P2", new Product("P2", "Мышь", 800),
            "P3", new Product("P3", "Монитор", 15000)
    );

    @Override
    public Product findById(String id) {
        simulateSlowLookup();
        return database.get(id);
    }

    private void simulateSlowLookup() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
