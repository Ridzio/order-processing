package com.aston.orders.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

/**
 * Товар. У каждого товара есть свой набор доступных доп.товаров
 * (availableAddOns) — например, для телефона это стекло, наклейка,
 * гарантия. Именно эти доп.товары клиент выбирает при оформлении заказа.
 */
@Getter
@AllArgsConstructor
public class Product {

    private final String id;
    private final String name;
    private final double price;
    private final List<AddOn> availableAddOns;

    @Override
    public String toString() {
        return name + " (" + price + " руб.)";
    }
}
