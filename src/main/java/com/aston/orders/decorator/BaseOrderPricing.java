package com.aston.orders.decorator;

import com.aston.orders.entity.Order;

public class BaseOrderPricing implements OrderPricing {

    private final Order order;

    public BaseOrderPricing(Order order) {
        this.order = order;
    }

    @Override
    public double getPrice() {
        return order.getProductsTotal();
    }

    @Override
    public String describe() {
        return "Стоимость товаров";
    }
}
