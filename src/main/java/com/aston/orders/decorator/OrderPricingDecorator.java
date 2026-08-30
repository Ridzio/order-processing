package com.aston.orders.decorator;

public abstract class OrderPricingDecorator implements OrderPricing {

    protected final OrderPricing wrapped;

    protected OrderPricingDecorator(OrderPricing wrapped) {
        this.wrapped = wrapped;
    }
}
