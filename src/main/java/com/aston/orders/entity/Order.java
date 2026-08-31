package com.aston.orders.entity;

import java.util.Collections;
import java.util.List;

/**
 * Заказ. Намеренно не имеет публичного конструктора с кучей аргументов —
 * собирается через {@link com.aston.orders.builder.OrderBuilder},
 * чтобы не плодить телескопические конструкторы (со временем набор полей
 * растёт: адрес доставки, промокод и т.д.).
 * <p>
 * Заказ здесь ровно один товар (пользователь выбирает его в консоли)
 * плюс произвольный набор доп.товаров к нему.
 */
public class Order {

    private final String id;
    private final Customer customer;
    private final Product product;
    private final List<AddOn> selectedAddOns;

    public Order(String id, Customer customer, Product product, List<AddOn> selectedAddOns) {
        this.id = id;
        this.customer = customer;
        this.product = product;
        this.selectedAddOns = selectedAddOns;
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public List<AddOn> getSelectedAddOns() {
        return Collections.unmodifiableList(selectedAddOns);
    }
}
