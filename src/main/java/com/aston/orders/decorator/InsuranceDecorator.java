package com.aston.orders.decorator;

public class InsuranceDecorator extends OrderPricingDecorator {

    private static final double INSURANCE_RATE = 0.02;

    public InsuranceDecorator(OrderPricing wrapped) {
        super(wrapped);
    }

    @Override
    public double getPrice() {
        double base = wrapped.getPrice();
        return base + base * INSURANCE_RATE;
    }

    @Override
    public String describe() {
        return wrapped.describe() + " + страховка (2%)";
    }
}
