package com.aston.orders.decorator;

public class GiftWrapDecorator extends OrderPricingDecorator {

    private static final double GIFT_WRAP_COST = 150;

    public GiftWrapDecorator(OrderPricing wrapped) {
        super(wrapped);
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + GIFT_WRAP_COST;
    }

    @Override
    public String describe() {
        return wrapped.describe() + " + подарочная упаковка";
    }
}
