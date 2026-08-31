package com.aston.orders.decorator;

import com.aston.orders.entity.AddOn;

/**
 * Обоснование паттерна: клиент может выбрать любое количество доп.товаров
 * в любой комбинации (только гарантию, только стекло, всё сразу и т.д.).
 * Наследованием пришлось бы городить подкласс на каждую комбинацию.
 * Decorator оборачивает базовую цену слоями — на каждый выбранный AddOn
 * один и тот же класс декоратора, просто с разными данными.
 */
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
