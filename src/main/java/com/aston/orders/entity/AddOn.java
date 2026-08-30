package com.aston.orders.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public class AddOn {

    private final String name;
    private final double price;

    @Override
    public String toString() {
        return name + " (+" + price + " руб.)";
    }
}
