package com.aston.orders.proxy;

import com.aston.orders.entity.AddOn;
import com.aston.orders.entity.Product;

import java.util.List;
import java.util.Map;

/**
 * Имитация обращения к БД/внешнему сервису — с задержкой.
 */
public class ProductCatalogImpl implements ProductCatalog {

    private final Map<String, Product> database = Map.of(
            "P1", new Product("P1", "Samsung", 19000, List.of(
                    new AddOn("Наклейка стекла", 500),
                    new AddOn("Защитное стекло", 500),
                    new AddOn("Гарантия на 1 год", 1000)
            )),
            "P2", new Product("P2", "Xiaomi (планшет)", 25000, List.of(
                    new AddOn("Наклейка стекла", 500),
                    new AddOn("Защитное стекло", 800),
                    new AddOn("Гарантия на 1 год", 1500)
            ))
    );

    @Override
    public Product findById(String id) {
        simulateSlowLookup();
        return database.get(id);
    }

    @Override
    public List<Product> findAll() {
        simulateSlowLookup();
        return List.copyOf(database.values());
    }

    private void simulateSlowLookup() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
