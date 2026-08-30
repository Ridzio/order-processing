package com.aston.orders.builder;

import com.aston.orders.entity.Customer;
import com.aston.orders.entity.Order;
import com.aston.orders.entity.Product;

import java.util.ArrayList;
import java.util.List;

/**
 * Builder для {@link Order}.
 * Обоснование паттерна: у заказа есть обязательные (id, customer, products)
 * и опциональные (giftWrap, insured) поля — их набор со временем растёт
 * (промокод, адрес доставки и т.д.), и конструктор с 6-7 аргументами
 * читать и вызывать неудобно и легко перепутать порядок.
 */
public class OrderBuilder {

    private String id;
    private Customer customer;
    private final List<Product> products = new ArrayList<>();
    private boolean giftWrap = false;
    private boolean insured = false;

    public OrderBuilder id(String id) {
        this.id = id;
        return this;
    }

    public OrderBuilder customer(Customer customer) {
        this.customer = customer;
        return this;
    }

    public OrderBuilder addProduct(Product product) {
        this.products.add(product);
        return this;
    }

    public OrderBuilder withGiftWrap() {
        this.giftWrap = true;
        return this;
    }

    public OrderBuilder withInsurance() {
        this.insured = true;
        return this;
    }

    public Order build() {
        if (id == null || customer == null || products.isEmpty()) {
            throw new IllegalStateException("Заказ должен содержать id, покупателя и хотя бы один товар");
        }
        return new Order(id, customer, products, giftWrap, insured);
    }
}
