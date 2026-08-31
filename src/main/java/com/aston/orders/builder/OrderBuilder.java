package com.aston.orders.builder;

import com.aston.orders.entity.AddOn;
import com.aston.orders.entity.Customer;
import com.aston.orders.entity.Order;
import com.aston.orders.entity.Product;

import java.util.ArrayList;
import java.util.List;

/**
 * Builder для {@link Order}.
 * Обоснование паттерна: у заказа есть обязательные (id, customer, product)
 * и опциональное поле переменной длины (список выбранных доп.товаров),
 * который заполняется по одному элементу за раз в цикле — удобного способа
 * сделать это через конструктор с фиксированным набором аргументов нет.
 */
public class OrderBuilder {

    private final List<AddOn> selectedAddOns = new ArrayList<>();
    private String id;
    private Customer customer;
    private Product product;

    public OrderBuilder id(String id) {
        this.id = id;
        return this;
    }

    public OrderBuilder customer(Customer customer) {
        this.customer = customer;
        return this;
    }

    public OrderBuilder product(Product product) {
        this.product = product;
        return this;
    }

    public OrderBuilder addAddOn(AddOn addOn) {
        this.selectedAddOns.add(addOn);
        return this;
    }

    public Order build() {
        if (id == null || customer == null || product == null) {
            throw new IllegalStateException("Заказ должен содержать id, покупателя и товар");
        }
        return new Order(id, customer, product, selectedAddOns);
    }
}
