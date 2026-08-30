package com.aston.orders.decorator;

import com.aston.orders.entity.AddOn;


public class AddOnDecorator extends OrderPricingDecorator {

    private final AddOn addOn;

    public AddOnDecorator(OrderPricing wrapped, AddOn addOn) {
        super(wrapped);
        this.addOn = addOn;
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + addOn.getPrice();
    }

    @Override
    public String describe() {
        return wrapped.describe() + " + " + addOn.getName();
    }
}
