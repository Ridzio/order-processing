package com.aston.orders.entity;

import java.util.Collections;
import java.util.List;

/**
 * Заказ. Намеренно не имеет публичного конструктора с кучей аргументов —
 * собирается через {@link com.aston.orders.builder.OrderBuilder},
 * чтобы не плодить телескопические конструкторы (giftWrap, insurance и т.д.
 * со временем добавятся ещё).
 */
public class Order {

    private final String id;
    private final Customer customer;
    private final List<Product> products;
    private final boolean giftWrap;
    private final boolean insured;

    public Order(String id, Customer customer, List<Product> products, boolean giftWrap, boolean insured) {
        this.id = id;
        this.customer = customer;
        this.products = products;
        this.giftWrap = giftWrap;
        this.insured = insured;
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public boolean isGiftWrap() {
        return giftWrap;
    }

    public boolean isInsured() {
        return insured;
    }

    public double getProductsTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }
}
