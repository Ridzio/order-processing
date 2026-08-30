package com.aston.orders.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;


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
